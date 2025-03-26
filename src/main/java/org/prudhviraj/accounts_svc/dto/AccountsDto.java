package org.prudhviraj.accounts_svc.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Schema(
        name = "Accounts",
        description = "Schema representing account details in Save Money Bank"
)
@Data
public class AccountsDto {

    @Schema(
            description = "Unique account number assigned by Save Money Bank",
            example = "8905414341"
    )
    @NotNull(message = "Account number cannot be null")
    private Long accountNumber;

    @Schema(
            description = "Type of the bank account (Savings, Current, or Business)",
            example = "Savings"
    )
    @NotBlank(message = "Account type cannot be empty")
    @Pattern(regexp = "^(Savings|Current|Business)$", message = "Account type must be 'Savings', 'Current', or 'Business'")
    private String accountType;

    @Schema(
            description = "Branch address where the account is registered",
            example = "123, Kowthalam , Kurnool, Andhra Pradesh, India"
    )
    @NotBlank(message = "Branch address cannot be empty")
    @Size(max = 255, message = "Branch address must be at most 255 characters")
    private String branchAddress;
}
