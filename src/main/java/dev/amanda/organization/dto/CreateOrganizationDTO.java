package dev.amanda.organization.dto;

import dev.amanda.organization.application.validations.ValidHostname;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.Length;

public class CreateOrganizationDTO {
    @NotBlank()
    @Length(min = 3, max = 80)
    public String name;

    @NotBlank()
    @Length(min = 3, max = 80)
    public String adminFirstName;

    @NotBlank()
    @Length(min = 3, max = 80)
    public String adminLastName;

    @NotBlank()
    @Length(min = 3, max = 80)
    @Email
    public String adminEmail;

    @NotBlank()
    @Length(min = 3, max = 15)
    @ValidHostname()
    public String hostname;

    public String adminAvatarKey;
}
