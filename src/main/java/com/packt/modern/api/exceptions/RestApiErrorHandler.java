
package com.packt.modern.api.exceptions;

import jakarta.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.http.converter.HttpMessageNotWritableException;
import org.springframework.web.HttpMediaTypeNotAcceptableException;
import org.springframework.web.HttpMediaTypeNotSupportedException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class RestApiErrorHandler {

    private static final Logger log =
            LoggerFactory.getLogger(RestApiErrorHandler.class);

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Error> handleException(
            HttpServletRequest request,
            Exception ex) {

        log.error("Unexpected error while processing request", ex);

        return createErrorResponse(
                request,
                ErrorCode.GENERIC_ERROR,
                HttpStatus.INTERNAL_SERVER_ERROR
        );
    }

    @ExceptionHandler(HttpMediaTypeNotSupportedException.class)
    public ResponseEntity<Error> handleHttpMediaTypeNotSupportedException(
            HttpServletRequest request,
            HttpMediaTypeNotSupportedException ex) {

        log.warn("Unsupported media type: {}", ex.getMessage());

        return createErrorResponse(
                request,
                ErrorCode.HTTP_MEDIATYPE_NOT_SUPPORTED,
                HttpStatus.UNSUPPORTED_MEDIA_TYPE
        );
    }

    @ExceptionHandler(HttpMessageNotWritableException.class)
    public ResponseEntity<Error> handleHttpMessageNotWritableException(
            HttpServletRequest request,
            HttpMessageNotWritableException ex) {

        log.error("Could not write HTTP message", ex);

        return createErrorResponse(
                request,
                ErrorCode.HTTP_MESSAGE_NOT_WRITABLE,
                HttpStatus.INTERNAL_SERVER_ERROR
        );
    }

    @ExceptionHandler(HttpMediaTypeNotAcceptableException.class)
    public ResponseEntity<Error> handleHttpMediaTypeNotAcceptableException(
            HttpServletRequest request,
            HttpMediaTypeNotAcceptableException ex) {

        log.warn("Unacceptable media type: {}", ex.getMessage());

        return createErrorResponse(
                request,
                ErrorCode.HTTP_MEDIA_TYPE_NOT_ACCEPTABLE,
                HttpStatus.NOT_ACCEPTABLE
        );
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Error> handleHttpMessageNotReadableException(
            HttpServletRequest request,
            HttpMessageNotReadableException ex) {

        log.warn("Could not read HTTP message: {}", ex.getMessage());

        return createErrorResponse(
                request,
                ErrorCode.HTTP_MESSAGE_NOT_READABLE,
                HttpStatus.BAD_REQUEST
        );
    }

    private ResponseEntity<Error> createErrorResponse(
            HttpServletRequest request,
            ErrorCode errorCode,
            HttpStatus httpStatus) {

        Error error = ErrorUtils.createError(
                errorCode.getMessage(),
                errorCode.getErrCode(),
                httpStatus.value()
        );

        error.setUrl(request.getRequestURL().toString());
        error.setReqMethod(request.getMethod());

        return new ResponseEntity<>(error, httpStatus);
    }
}
