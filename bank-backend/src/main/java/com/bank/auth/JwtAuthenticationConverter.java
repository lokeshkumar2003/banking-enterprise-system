package com.bank.auth;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.convert.converter.Converter;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.AbstractOAuth2TokenAuthenticationToken;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Slf4j
@Component
@RequiredArgsConstructor
public class JwtAuthenticationConverter
        implements Converter<Jwt, UsernamePasswordAuthenticationToken> {

    private final BankUserDetailsService userDetailsService;

    @Override
    public UsernamePasswordAuthenticationToken convert(Jwt jwt) {
        String sub = jwt.getSubject();
        UUID userId = UUID.fromString(sub);

        String email = jwt.getClaimAsString("email");

        log.debug("Converting JWT for sub={}, email={}", sub, email);

        BankUserDetails baseDetails = userDetailsService.loadByUserId(userId);

        // Rebuild with email from JWT claim (email is not stored in our DB lookup)
        BankUserDetails details = BankUserDetails.builder()
                .userId(baseDetails.getUserId())
                .email(email)
                .roles(baseDetails.getRoles())
                .permissions(baseDetails.getPermissions())
                .build();

        return new UsernamePasswordAuthenticationToken(details, jwt, details.getAuthorities());
    }
}
