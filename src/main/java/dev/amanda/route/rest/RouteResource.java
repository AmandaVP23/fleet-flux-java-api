package dev.amanda.route.rest;

import dev.amanda.infrastructure.oidc.AuthContext;
import dev.amanda.infrastructure.oidc.AuthContextProvider;
import dev.amanda.infrastructure.shared.PageResult;
import dev.amanda.infrastructure.shared.domain.Coordinates;
import dev.amanda.route.application.filters.RouteFilter;
import dev.amanda.route.application.use_cases.CreateRouteUseCase;
import dev.amanda.route.application.use_cases.GetRoutePositionsUseCase;
import dev.amanda.route.application.use_cases.GetRouteReviewUseCase;
import dev.amanda.route.application.use_cases.ListRoutesUseCase;
import dev.amanda.route.domain.RoutePreview;
import dev.amanda.route.domain.RouteStatus;
import dev.amanda.route.dto.CreateRouteRequestDTO;
import dev.amanda.route.dto.RouteResponseDTO;
import dev.amanda.telemetry.dto.VehiclePositionResponseDTO;
import dev.amanda.user.domain.Roles;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.openapi.annotations.parameters.Parameter;

import java.util.List;

@Path("/routes")
public class RouteResource {

    @Inject
    AuthContextProvider authProvider;

    @Inject
    CreateRouteUseCase createRouteUseCase;

    @Inject
    GetRouteReviewUseCase getRouteReviewUseCase;

    @Inject
    ListRoutesUseCase listRoutesUseCase;

    @Inject
    GetRoutePositionsUseCase getRoutePositionsUseCase;

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    @RolesAllowed({ Roles.SUPER_ADMIN, Roles.ORG_ADMIN, Roles.FLEET_MANAGER })
    public PageResult<RouteResponseDTO> list(
            @QueryParam("page") @DefaultValue("0") int page,
            @QueryParam("size") @DefaultValue("20") int size,
            @QueryParam("sortBy") @DefaultValue("createdAt") String sortBy,
            @QueryParam("direction") @DefaultValue("asc") String direction,
            @Parameter(
                    name = "organizationId",
                    description = "Only usable by SUPER_ADMIN."
            )
            @QueryParam("organizationId") Long organizationId,
            @QueryParam("status") RouteStatus status
    ) {
        AuthContext authContext = authProvider.get();
        RouteFilter filter = new RouteFilter(organizationId, status);
        return listRoutesUseCase.execute(page, size, sortBy, direction, filter, authContext);
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @RolesAllowed({ Roles.ORG_ADMIN, Roles.FLEET_MANAGER })
    public RouteResponseDTO create(@Valid CreateRouteRequestDTO createRouteRequestDTO) {
        AuthContext authContext = authProvider.get();

        return createRouteUseCase.execute(createRouteRequestDTO, authContext);
    }

    @GET
    @Path("/review")
    @Produces(MediaType.APPLICATION_JSON)
    @RolesAllowed({ Roles.SUPER_ADMIN, Roles.ORG_ADMIN, Roles.FLEET_MANAGER })
    public RoutePreview getReview(@BeanParam @Valid RoutePreviewQuery query) {
        Coordinates origin = new Coordinates(query.getOriginLat(), query.getOriginLon());
        Coordinates destination = new Coordinates(query.getDestinationLat(), query.getDestinationLon());

        return getRouteReviewUseCase.execute(origin, destination);
    }

    @GET
    @Path("/{id}/positions")
    @Produces(MediaType.APPLICATION_JSON)
    @RolesAllowed({ Roles.SUPER_ADMIN, Roles.ORG_ADMIN, Roles.FLEET_MANAGER })
    public List<VehiclePositionResponseDTO> getPositions(@PathParam("id") Long id) {
        AuthContext authContext = authProvider.get();

        return getRoutePositionsUseCase.execute(id, authContext);
    }

}
