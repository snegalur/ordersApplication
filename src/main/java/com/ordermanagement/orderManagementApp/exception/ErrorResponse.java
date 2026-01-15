package com.ordermanagement.orderManagementApp.exception;

public record ErrorResponse(int status, String message, java.time.Instant timeStamp) {
}
