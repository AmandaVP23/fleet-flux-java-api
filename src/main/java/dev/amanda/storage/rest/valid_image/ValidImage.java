package dev.amanda.storage.rest.valid_image;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Target({ ElementType.FIELD, ElementType.PARAMETER })
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = ValidImageValidator.class)
@Documented
public @interface ValidImage {

    String message() default "must be a JPEG, PNG or WebP image of at most 5 MB";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
