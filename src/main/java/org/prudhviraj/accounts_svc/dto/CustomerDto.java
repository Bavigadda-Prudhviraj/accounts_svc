package org.prudhviraj.accounts_svc.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Schema(
        name = "Customer",
        description = "schema to hold customer information"
)
public class CustomerDto {

    @Schema(
            description = "Name of the customer",
            example = "Bavigadda Prudhviraj"
    )
    @NotBlank(message = "Name is required")
    @Size(min = 2, max = 100, message = "Name must be between 2 and 100 characters")
    private String name;

    @Schema(
            description = "Email of the customer",
            example = "prudhviraj729@gmail.com"
    )
    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;

    @Schema(
            description = "Mobile number of the customer, optionally starting with +91 followed by a 10-digit number starting with 6, 7, 8, or 9",
            example = "+919666789683"
    )
    @NotBlank(message = "Mobile number is required")
    @Pattern(
            regexp = "^(\\+91)?[6-9]\\d{9}$",
            message = "Invalid mobile number. It should be 10 digits starting with 6, 7, 8, or 9, optionally prefixed with +91."
    )
    private String mobileNumber;
}