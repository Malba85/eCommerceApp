package com.packt.modern.api.exceptions;

public class ErrorUtils {

    private ErrorUtils() {
    }

    /**
     * Creates and return an error object
     *
     * @param errMsgKey
     * @param errorCode
     * @param httpStatusCode
     * @param url
     * @return error
     */
    public static Error createError(
            final String message,
            final String errorCode,
            final int httpStatusCode
    ) {
        Error error = new Error();

        error.setMessage(message);
        error.setErrorCode(errorCode);
        error.setStatus(httpStatusCode);

        return error;
    }
}