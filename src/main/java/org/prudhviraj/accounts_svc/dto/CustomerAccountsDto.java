package org.prudhviraj.accounts_svc.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.Data;

@Schema(
        name = "CustomerAccountDetails",
        description = "Schema representing customer and account details in Save Money Bank"
)
@Data
public class CustomerAccountsDto {

    @Schema(
            description = "Full name of the customer",
            example = "Bavigadda Prudhviraj"
    )
    @NotBlank(message = "Name is required")
    @Size(min = 2, max = 100, message = "Name must be between 2 and 100 characters")
    private String name;

    @Schema(
            description = "Email address of the customer",
            example = "prudhviraj729@gmail.com"
    )
    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;

    @Schema(
            description = "Mobile number of the customer (should be 10 digits, starting with 6, 7, 8, or 9)",
            example = "6302610681"
    )
    @NotBlank(message = "Mobile number is required")
    @Pattern(
            regexp = "^[6-9]\\d{9}$",
            message = "Invalid mobile number. It should be 10 digits and start with 6, 7, 8, or 9."
    )
    private String mobileNumber;

    @Schema(
            description = "Unique account number associated with the customer",
            example = "8905414341"
    )
    @NotNull(message = "Account number is required")
    private Long accountNumber;

    @Schema(
            description = "Type of bank account (Savings, Current, or Business)",
            example = "Savings"
    )
    @NotBlank(message = "Account type is required")
    @Pattern(regexp = "^(Savings|Current|Business)$", message = "Account type must be Savings, Current, or Business")
    private String accountType;

    @Schema(
            description = "Branch address where the account is registered",
            example = "123, MG Road, Hyderabad, Telangana, India"
    )
    @NotBlank(message = "Branch address is required")
    @Size(max = 255, message = "Branch address should not exceed 255 characters")
    private String branchAddress;
}
