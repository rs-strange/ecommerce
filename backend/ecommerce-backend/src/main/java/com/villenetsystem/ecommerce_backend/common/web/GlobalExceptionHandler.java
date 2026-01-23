package com.villenetsystem.ecommerce_backend.common.web;

import com.villenetsystem.ecommerce_backend.auth.domain.exception.InvalidCredentialsException;
import com.villenetsystem.ecommerce_backend.products.domain.exception.ProductDeletedException;
import com.villenetsystem.ecommerce_backend.products.domain.exception.ProductNotFoundException;
import com.villenetsystem.ecommerce_backend.users.domain.exception.InvalidUserIdException;
import com.villenetsystem.ecommerce_backend.users.domain.exception.UserNotFoundException;
import com.villenetsystem.ecommerce_backend.users.application.constants.ErrorMessages;
import com.villenetsystem.ecommerce_backend.users.domain.exception.InvalidEmailException;
import com.villenetsystem.ecommerce_backend.users.domain.exception.UserAlreadyExistsException;
import com.villenetsystem.ecommerce_backend.common.error.ApiErrorResponse;
import com.villenetsystem.ecommerce_backend.common.error.ErrorResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;

@RestControllerAdvice
public class GlobalExceptionHandler {

    Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    private ResponseEntity<ApiErrorResponse> buildResponse(
            String code, String message, HttpStatus status, String path) {
        ApiErrorResponse response = new ApiErrorResponse(
                code, message, status.value(), path, Instant.now());

        return ResponseEntity.status(status).body(response);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiErrorResponse> handleValidationErrors(
            MethodArgumentNotValidException ex,
            HttpServletRequest request
    ) {
        logger.warn(ex.getMessage());

        ApiErrorResponse response = new ApiErrorResponse(
                "VALIDATION_ERROR",
                "Request validation failed",
                HttpStatus.BAD_REQUEST.value(),
                request.getRequestURI(),
                Instant.now()
        );

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(response);
    }


    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiErrorResponse> handleGenericException(Exception ex, HttpServletRequest request) {
        logger.error("Unexpected error", ex);

        return buildResponse("INTERNAL_SERVER_ERROR", ErrorMessages.UNEXPECTED_ERROR,
                HttpStatus.INTERNAL_SERVER_ERROR, request.getRequestURI());
    }

   @ExceptionHandler(UserAlreadyExistsException.class)
   @ResponseStatus(HttpStatus.CONFLICT)
   public ErrorResponse handleUserAlreadyExists(UserAlreadyExistsException ex,
                                                                      HttpServletRequest request){
       logger.warn(ex.getMessage());
       return ErrorResponse.of("USER_ALREADY_EXISTS", ex.getMessage());
   }

    @ExceptionHandler(InvalidEmailException.class)
    public ResponseEntity<ApiErrorResponse> handleInvalidEmail(InvalidEmailException ex, HttpServletRequest request) {
       logger.warn(ex.getMessage());
        return buildResponse("INVALID_EMAIL", ex.getMessage(),
                HttpStatus.BAD_REQUEST, request.getRequestURI());
    }

    @ExceptionHandler(UserNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handleUserNotFound(UserNotFoundException ex){
        return ErrorResponse.of("USER_NOT_FOUND", ex.getMessage());
    }

    @ExceptionHandler(InvalidUserIdException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse handleInvalidUserId(InvalidUserIdException ex){
        logger.warn(ex.getMessage());
        return ErrorResponse.of("INVALID_USER_ID", ex.getMessage());
    }

    @ExceptionHandler(InvalidCredentialsException.class)
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    public ErrorResponse handleInvalidCredentialsException(InvalidCredentialsException ex) {
        return ErrorResponse.of("INVALID_CREDENTIALS", "The provided credentials are invalid.");
    }

    @ExceptionHandler(ProductNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handleProductNotFoundException(ProductNotFoundException ex) {
        logger.warn(ex.getMessage());
        return ErrorResponse.of("PRODUCT_NOT_FOUND", ex.getMessage());
    }

    @ExceptionHandler(ProductDeletedException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handleProductDeleted(ProductDeletedException ex) {
        return ErrorResponse.of("PRODUCT_NOT_FOUND", ex.getMessage());
    }
}
