package dev.amanda.infrastructure.oidc;

import dev.amanda.user.domain.Role;
import dev.amanda.user.domain.Roles;
import io.quarkus.security.ForbiddenException;
import io.quarkus.security.identity.SecurityIdentity;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import org.eclipse.microprofile.jwt.JsonWebToken;

import java.util.Arrays;

@RequestScoped
public class AuthContextProvider {

    @Inject
    SecurityIdentity identity;

    @Inject
    JsonWebToken jwt;

    public AuthContext get() {
        AuthContext ctx = new AuthContext();

        ctx.role = Arrays.stream(Role.values())
                .map(Role::getValue)
                .filter(this::hasRole)
                .findFirst()
                .orElseThrow(() -> new ForbiddenException("Role is null"));

        ctx.userKeycloakId = getUserKeycloakId();
        ctx.organizationId =  ctx.role.equals(Roles.SUPER_ADMIN) ? null : this.getOrganizationId();

        return ctx;
    }

    public Long getOrganizationId() {
        String value = jwt.getClaim("organization_id");

        if (value == null || value.isEmpty()) {
            throw new ForbiddenException("Missing organization_id claim");
        }
        try {
            return Long.valueOf(value.trim());
        } catch (NumberFormatException e) {
            throw new ForbiddenException("Invalid organization_id claim");
        }
    }

    public boolean hasRole(String role) {
        return identity.hasRole(role);
    }

    public String getUserKeycloakId() {
        return jwt.getSubject();
    }

    public String getEmail() {
        return jwt.getClaim("email");
    }

    public boolean isSuperAdmin() {
        return hasRole(Roles.SUPER_ADMIN);
    }
}
