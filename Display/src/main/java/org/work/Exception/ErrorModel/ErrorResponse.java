package org.work.Exception.ErrorModel;

import java.time.LocalDateTime;

// for getting these controlled response for error
public class ErrorResponse {
    LocalDateTime timeStamp;
    String errorMessage;
    String errorCode;
    String errorDetails;

    public ErrorResponse( String errorDetails, String errorCode, String errorMessage) {
        this.timeStamp = LocalDateTime.now();
        this.errorDetails = errorDetails;
        this.errorCode = errorCode;
        this.errorMessage = errorMessage;
    }

    public ErrorResponse(String errorMessage, String errorCode) {
        this.timeStamp = LocalDateTime.now();
        this.errorMessage = errorMessage;
        this.errorCode = errorCode;
    }

    public LocalDateTime getTimeStamp() {
        return timeStamp;
    }

    public void setTimeStamp(LocalDateTime timeStamp) {
        this.timeStamp = timeStamp;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public String getErrorCode() {
        return errorCode;
    }

    public void setErrorCode(String errorCode) {
        this.errorCode = errorCode;
    }

    public String getErrorDetails() {
        return errorDetails;
    }

    public void setErrorDetails(String errorDetails) {
        this.errorDetails = errorDetails;
    }
}
