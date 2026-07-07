package com.bank.auth;

import com.bank.model.entity.RolePermission;
import com.bank.model.entity.UserRole;
import com.bank.repository.RolePermissionRepository;
import com.bank.repository.UserRoleRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class BankUserDetailsService {

    private final UserRoleRepository userRoleRepository;
    private final RolePermissionRepository rolePermissionRepository;

    // ponytail: simple in-memory cache to avoid repeated DB hits per request; replace with @Cacheable + Caffeine when cache dep is added
    private final Map<UUID, BankUserDetails> cache = new HashMap<>();

    @Transactional(readOnly = true)
    public BankUserDetails loadByUserId(UUID userId) {
        BankUserDetails cached = cache.get(userId);
        if (cached != null) {
            log.debug("BankUserDetails cache hit for userId={}", userId);
            return cached;
        }

        log.debug("Loading roles/permissions for userId={}", userId);

        List<UserRole> userRoles = userRoleRepository.findByUserIdAndIsDeletedFalse(userId);

        Set<String> roles = new HashSet<>();
        Set<String> permissions = new HashSet<>();

        for (UserRole userRole : userRoles) {
            String roleName = userRole.getRole().getName();
            roles.add(roleName);

            List<RolePermission> rolePermissions =
                    rolePermissionRepository.findByRoleIdAndIsDeletedFalse(userRole.getRole().getId());

            for (RolePermission rp : rolePermissions) {
                permissions.add(rp.getPermission().getName());
            }
        }

        BankUserDetails details = BankUserDetails.builder()
                .userId(userId)
                .email(null) // email not available in DB lookup; set by converter from JWT claim
                .roles(roles)
                .permissions(permissions)
                .build();

        cache.put(userId, details);
        return details;
    }

    public void evict(UUID userId) {
        cache.remove(userId);
    }
}
