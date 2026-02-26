package com.theara.OperationalizationApplication.constant;
import lombok.Getter;

@Getter
public enum ApiConstant {

    SUCCESS("200", "Successfully!"),
    FAILED("400", "Failed!"),
    CREATED("201", "Created successfully."),
    //Error msg

    GENERAL_ERROR("500", "Something went wrong on our end. Please try again later."),
    USER_ID_NOT_FOUND("404", "User ID %s not found."),
    USER_NAME_NOT_FOUND("404", "User name %s not found."),
    USER_NOT_FOUND_CODE("404", "User not found."),
    ROLE_NOT_FOUND("404", "Role not found."),
    UN_AUTHORIZATION("401", "Unauthorized access."),
    FORBIDDEN("403", "Forbidden access."),
    BAD_REQUEST("400", "Bad request."),
    INTERNAL_SERVER_ERROR("500", "Internal server error."),
    NOT_IMPLEMENTED("501", "Not implemented."),
    SERVICE_UNAVAILABLE("503", "Service unavailable."),

    // Status codes
    ACTIVE("ACTIVE", "Active"),
    IN_ACTIVE("INACTIVE", "Inactive"),
    BLK("BLOCK", "Blocked");


    private final String key;
    private final String description;

    ApiConstant(String key, String description) {
        this.key = key;
        this.description = description;
    }
    public String getFormattedDescription(Object... args) {
        return String.format(description, args);
    }
}
