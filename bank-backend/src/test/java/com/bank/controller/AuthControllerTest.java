package com.bank.controller;

import com.bank.auth.BankUserDetails;
import com.bank.auth.BankUserDetailsService;
import com.bank.auth.JwtAuthenticationConverter;
import com.bank.auth.JwtProperties;
import com.bank.model.entity.UserProfile;
import com.bank.repository.UserProfileRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.data.jpa.JpaRepositoriesAutoConfiguration;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.boot.autoconfigure.orm.jpa.HibernateJpaAutoConfiguration;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Optional;
import java.util.Set;
import java.util.UUID;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(
    controllers = AuthController.class,
    excludeAutoConfiguration = {
        DataSourceAutoConfiguration.class,
        HibernateJpaAutoConfiguration.class,
        JpaRepositoriesAutoConfiguration.class
    }
)
class AuthControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private UserProfileRepository userProfileRepository;

    @MockitoBean
    private BankUserDetailsService bankUserDetailsService;

    @TestConfiguration
    static class TestConfig {
        @Bean
        JwtProperties jwtProperties() {
            JwtProperties props = new JwtProperties();
            props.setSecret("test-secret-key-that-is-long-enough-for-hs256");
            props.setIssuer("https://test.supabase.co/auth/v1");
            return props;
        }

        @Bean
        JwtAuthenticationConverter jwtAuthenticationConverter(BankUserDetailsService svc) {
            return new JwtAuthenticationConverter(svc);
        }
    }

    private BankUserDetails buildPrincipal(UUID userId) {
        return BankUserDetails.builder()
                .userId(userId)
                .email("test@example.com")
                .roles(Set.of("ADMIN"))
                .permissions(Set.of("customers:read"))
                .build();
    }

    @Test
    void getMe_authenticated_returns200WithUserData() throws Exception {
        UUID userId = UUID.randomUUID();
        BankUserDetails principal = buildPrincipal(userId);

        UserProfile profile = UserProfile.builder()
                .id(userId)
                .fullName("Test User")
                .avatarUrl("https://example.com/avatar.png")
                .isDeleted(false)
                .version(0)
                .build();

        when(userProfileRepository.findById(userId)).thenReturn(Optional.of(profile));

        mockMvc.perform(get("/v1/auth/me")
                        .with(SecurityMockMvcRequestPostProcessors.user(principal)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.userId").value(userId.toString()))
                .andExpect(jsonPath("$.email").value("test@example.com"))
                .andExpect(jsonPath("$.fullName").value("Test User"));
    }

    @Test
    void getMe_authenticated_noProfile_returns200WithNullFields() throws Exception {
        UUID userId = UUID.randomUUID();
        BankUserDetails principal = buildPrincipal(userId);

        when(userProfileRepository.findById(userId)).thenReturn(Optional.empty());

        mockMvc.perform(get("/v1/auth/me")
                        .with(SecurityMockMvcRequestPostProcessors.user(principal)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.userId").value(userId.toString()))
                .andExpect(jsonPath("$.fullName").isEmpty());
    }

    @Test
    void getMe_unauthenticated_returns401() throws Exception {
        mockMvc.perform(get("/v1/auth/me"))
                .andExpect(status().isUnauthorized());
    }
}
