package org.prudhviraj.accounts_svc.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

@AllArgsConstructor
@Data
@Schema(
        name = "ErrorResponse",
        description = "Schema to hold error response information"
)
public class ErrorResponseDto {

    @Schema(
            description = "API endpoint where the error occurred"
    )
    private String apiPath;

    @Schema(
            description = "HTTP status code representing the error"
    )
    private HttpStatus errorCode;

    @Schema(
            description = "Detailed error message"
    )
    private String errorMessage;

    @Schema(
            description = "Timestamp when the error occurred",
            example = "2024-03-20T14:30:00"
    )
    private LocalDateTime errorTime;
}