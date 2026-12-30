package dev.amanda.route.domain;

import dev.amanda.route.application.filters.RouteFilter;
import dev.amanda.route.exceptions.RouteNotFoundException;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import io.quarkus.panache.common.Page;
import io.quarkus.panache.common.Sort;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.*;

@ApplicationScoped
public class RouteRepository implements PanacheRepository<Route> {

    public Route findByIdOrThrow(long id) {
        return findByIdOptional(id)
                .orElseThrow(RouteNotFoundException::new);
    }

    public Optional<Route> findByIdAndOrgUnit(long id, long orgUnitId) {
        return find("id = ?1 and vehicle.organization.id = ?2", id, orgUnitId).firstResultOptional();
    }

    public Route findByIdAndOrgUnitOrThrow(long id, long orgUnitId) {
        return findByIdAndOrgUnit(id, orgUnitId).orElseThrow(RouteNotFoundException::new);
    }

    public List<Route> listPaginated(RouteFilter filter, int page, int size, Sort sort) {
        Where where = buildWhere(filter);

        // Qualify sort columns with the root alias: vehicle also has id/createdAt (BaseEntity)
        Sort qualifiedSort = Sort.empty().disableEscaping();
        sort.getColumns().forEach(c -> qualifiedSort.and("r." + c.getName(), c.getDirection()));

        return find("from Route r left join fetch r.vehicle" + where.clause(), qualifiedSort, where.params())
                .page(Page.of(page, size))
                .list();
    }

    public long count(RouteFilter filter) {
        Where where = buildWhere(filter);

        return count("from Route r" + where.clause(), where.params());
    }

    private Where buildWhere(RouteFilter filter) {
        List<String> conditions = new ArrayList<>();
        Map<String, Object> params = new HashMap<>();

        if (filter.organizationId() != null) {
            conditions.add("r.vehicle.organization.id = :orgId");
            params.put("orgId", filter.organizationId());
        }

        if (filter.status() != null) {
            conditions.add("r.status = :status");
            params.put("status", filter.status());
        }

        String clause = conditions.isEmpty() ? "" : " where " + String.join(" and ", conditions);
        return new Where(clause, params);
    }

    private record Where(String clause, Map<String, Object> params) {
    }
}
