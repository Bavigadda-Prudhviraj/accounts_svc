package org.prudhviraj.accounts_svc.dto;

/**
 * AccountsMsgDto is a simple Data Transfer Object (DTO) used to
 * encapsulate account-related information when sending messages
 * like email or SMS in the Message microservice.
 *
 * Using a Java `record` makes it immutable, concise, and automatically
 * generates getters, equals, hashCode, and toString methods.
 *
 * This class is typically used as the input/output of Spring Cloud Functions.
 */
public record AccountsMsgDto(
        Long accountNumber,   // Unique account number of the user; used in SMS and email messages
        String name,          // Name of the account holder; can be used in personalized messages
        String email,         // Email address; used when sending emails
        String mobileNumber   // Mobile number; used when sending SMS messages
) {
    // No explicit methods are required here because `record` automatically provides:
    // - Constructor with all fields
    // - Getter methods: accountNumber(), name(), email(), mobileNumber()
    // - toString() for logging/debugging
    // - equals() and hashCode() for comparisons
}
