package dev.amanda.route.domain;

import dev.amanda.route.exceptions.RouteNotFoundException;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class RouteRepository implements PanacheRepository<Route> {

    public Route findByIdOrThrow(long id) {
        return findByIdOptional(id)
                .orElseThrow(RouteNotFoundException::new);
    }

}
