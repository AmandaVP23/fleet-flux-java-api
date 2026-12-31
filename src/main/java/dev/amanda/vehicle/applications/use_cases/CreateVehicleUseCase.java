package dev.amanda.vehicle.applications.use_cases;

import dev.amanda.infrastructure.oidc.AuthContext;
import dev.amanda.organization.domain.Organization;
import dev.amanda.organization.domain.OrganizationRepository;
import dev.amanda.storage.application.StoredFileService;
import dev.amanda.storage.domain.FilePurpose;
import dev.amanda.storage.domain.StoredFile;
import dev.amanda.vehicle.applications.mappers.VehicleMapper;
import dev.amanda.vehicle.applications.mappers.VehicleResponseAssembler;
import dev.amanda.vehicle.domain.*;
import dev.amanda.vehicle.dto.CreateVehicleRequestDTO;
import dev.amanda.vehicle.dto.VehicleResponseDTO;
import dev.amanda.vehicle.domain.VehicleRepository;
import dev.amanda.vehicle_brand.domain.VehicleBrand;
import dev.amanda.vehicle_brand.domain.VehicleBrandRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@ApplicationScoped
@RequiredArgsConstructor
public class CreateVehicleUseCase {

    private final OrganizationRepository organizationRepository;
    private final VehicleBrandRepository vehicleBrandRepository;
    private final VehicleRepository vehicleRepository;
    private final VehicleMapper vehicleMapper;
    private final VehicleResponseAssembler vehicleResponseAssembler;
    private final StoredFileService storedFileService;

    @Transactional
    public VehicleResponseDTO execute(CreateVehicleRequestDTO dto, AuthContext authContext) {
        Long effectiveOrgId;

        if (authContext.isSuperAdmin()) {
            effectiveOrgId = dto.organizationId();
        } else {
            effectiveOrgId = authContext.getOrganizationId();
        }

        Organization organization = organizationRepository.findByIdOrThrow(effectiveOrgId);
        VehicleBrand vehicleBrand = vehicleBrandRepository.findActiveByIdOrThrow(dto.brandId());

        Vehicle vehicle = new Vehicle();
        vehicleMapper.updateVehicleFromDto(dto, vehicle);
        vehicle.setOrganization(organization);
        vehicle.setBrand(vehicleBrand);

        vehicleRepository.persist(vehicle);

        if (dto.photoKey() != null) {
            storedFileService.makePermanent(dto.photoKey(), FilePurpose.VEHICLE_PHOTO,  effectiveOrgId);
        }

        return vehicleResponseAssembler.toResponse(vehicle);
    }
}
