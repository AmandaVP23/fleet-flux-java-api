package dev.amanda.route.application.use_cases;

import dev.amanda.infrastructure.oidc.AuthContext;
import dev.amanda.infrastructure.shared.PageResult;
import dev.amanda.infrastructure.shared.application.OrganizationAccessService;
import dev.amanda.infrastructure.shared.application.PageRequestHelper;
import dev.amanda.route.application.filters.RouteFilter;
import dev.amanda.route.application.mappers.RouteMapper;
import dev.amanda.route.domain.RouteRepository;
import dev.amanda.route.dto.RouteResponseDTO;
import io.quarkus.panache.common.Sort;
import jakarta.enterprise.context.ApplicationScoped;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Set;

@ApplicationScoped
@RequiredArgsConstructor
public class ListRoutesUseCase {

    private static final Set<String> ALLOWED_SORT_FIELDS = Set.of("id", "createdAt", "scheduledTime");

    private final RouteRepository routeRepository;
    private final RouteMapper routeMapper;
    private final PageRequestHelper pageRequestHelper;
    private final OrganizationAccessService organizationAccessService;

    public PageResult<RouteResponseDTO> execute(int page, int size, String sortBy, String direction, RouteFilter filter, AuthContext authContext) {
        pageRequestHelper.validate(page, size, sortBy, direction, ALLOWED_SORT_FIELDS);

        Sort sort = pageRequestHelper.buildSort(sortBy, direction);

        Long organizationId = organizationAccessService.getOrganizationId(authContext, filter.organizationId());
        filter = filter.withOrganizationId(organizationId);

        long total = routeRepository.count(filter);

        List<RouteResponseDTO> data = routeRepository.listPaginated(filter, page, size, sort).stream()
                .map(routeMapper::toDto)
                .toList();

        return new PageResult<>(data, total, page, size);
    }
}
