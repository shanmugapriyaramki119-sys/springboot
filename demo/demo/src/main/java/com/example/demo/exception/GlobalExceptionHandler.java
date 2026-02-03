package com.example.demo.exception;

import com.example.demo.dto.ApiErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice//TO CATCH EXCEPTION AND SEND RESPONSE
public class GlobalExceptionHandler
{
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiErrorResponse>handleResourceNotFound(ResourceNotFoundException exception)
    {
        ApiErrorResponse response = new ApiErrorResponse(
                exception.getMessage(),
                404
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }
}
