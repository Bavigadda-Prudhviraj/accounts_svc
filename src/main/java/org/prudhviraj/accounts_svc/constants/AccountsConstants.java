package org.prudhviraj.accounts_svc.constants;

/**
 * This class defines constants used across the Accounts Service.
 * It includes account types, bank details, support information,
 * and standard HTTP status codes/messages.
 */
public class AccountsConstants {

    /**
     * Private constructor to prevent instantiation.
     * This class is a utility class that contains only static constants.
     * Instantiating this class is unnecessary, so the constructor is private
     * to prevent accidental instantiation.
     */
    private AccountsConstants() {}

    // ===================== Account Types =====================
    public static final String CHECKING = "Checking";
    public static final String SAVINGS = "Savings";
    public static final String BUSINESS = "Business";

    // ===================== Bank Information =====================
    public static final String BANK_NAME = "XYZ Bank";
    public static final String SUPPORT_EMAIL = "support@xyzbank.com";
    public static final String SUPPORT_PHONE = "+1-800-XYZ-BANK";
    public static final String ADDRESS = "123 Main Street, New York";

    // ===================== HTTP Status Codes & Messages =====================

    // 200 - Success
    public static final String STATUS_200 = "200";
    public static final String MESSAGE_200 = "Request processed successfully";

    // 201 - Created
    public static final String STATUS_201 = "201";
    public static final String MESSAGE_201 = "Account created successfully";

    // 400 - Bad Request
    public static final String STATUS_400 = "400";
    public static final String MESSAGE_400 = "Bad request. Please check your input";

    // 401 - Unauthorized
    public static final String STATUS_401 = "401";
    public static final String MESSAGE_401 = "Unauthorized access. Please log in";

    // 403 - Forbidden
    public static final String STATUS_403 = "403";
    public static final String MESSAGE_403 = "Forbidden. You don't have permission";

    // 404 - Not Found
    public static final String STATUS_404 = "404";
    public static final String MESSAGE_404 = "Resource not found";

    // 409 - Conflict
    public static final String STATUS_409 = "409";
    public static final String MESSAGE_409 = "Conflict. The request cannot be processed";

    // 417 - Expectation Failed (Custom Messages for Update/Delete)
    public static final String STATUS_417 = "417";
    public static final String MESSAGE_417_UPDATE = "Update operation failed. Please try again or contact Dev team";
    public static final String MESSAGE_417_DELETE = "Delete operation failed. Please try again or contact Dev team";

    // 500 - Internal Server Error
    public static final String STATUS_500 = "500";
    public static final String MESSAGE_500 = "An error occurred. Please try again or contact Dev team";

    // 503 - Service Unavailable
    public static final String STATUS_503 = "503";
    public static final String MESSAGE_503 = "Service unavailable. Please try again later";
}
