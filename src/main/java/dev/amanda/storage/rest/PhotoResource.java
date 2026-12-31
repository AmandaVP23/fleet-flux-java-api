package dev.amanda.storage.rest;

import dev.amanda.infrastructure.oidc.AuthContext;
import dev.amanda.infrastructure.oidc.AuthContextProvider;
import dev.amanda.storage.application.use_cases.UploadPhotoUseCase;
import dev.amanda.storage.domain.FilePurpose;
import dev.amanda.storage.dto.UploadResponseDTO;
import dev.amanda.storage.rest.valid_image.ValidImage;
import io.quarkus.security.Authenticated;
import jakarta.inject.Inject;
import jakarta.validation.constraints.NotNull;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.jboss.resteasy.reactive.RestForm;
import org.jboss.resteasy.reactive.multipart.FileUpload;

@Path("/photos")
public class PhotoResource {

    @Inject
    AuthContextProvider authProvider;

    @Inject
    UploadPhotoUseCase uploadPhotoUseCase;

    @POST
    @Consumes(MediaType.MULTIPART_FORM_DATA)
    @Produces(MediaType.APPLICATION_JSON)
    @Authenticated
    public UploadResponseDTO upload(@RestForm("file") @NotNull @ValidImage FileUpload file,
                                    @RestForm @NotNull FilePurpose purpose,
                                    @RestForm Long organizationId) {
        AuthContext authContext = authProvider.get();

        return uploadPhotoUseCase.execute(file, purpose, organizationId, authContext);
    }
}
