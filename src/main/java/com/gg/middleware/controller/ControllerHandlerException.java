package com.gg.middleware.controller;


import com.gg.middleware.dto.Response;
import com.gg.middleware.exception.MiddlewareException;
import jakarta.mail.MessagingException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Slf4j
public class ControllerHandlerException {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> exceptionResponse(MethodArgumentNotValidException ex){
        log.error("\nError en la aplicacion",ex);
        var field = ex.getFieldErrors().getLast();
        return ResponseEntity.badRequest().body(new Response(HttpStatus.BAD_REQUEST.value(), field.getDefaultMessage()));
    }

    @ExceptionHandler(MiddlewareException.class)
    public ResponseEntity<?> emailExceptionResponse(MiddlewareException ex){
        log.error("\nError en la aplicacion",ex);;
        return ResponseEntity.badRequest().body(new Response(HttpStatus.BAD_REQUEST.value(), ex.getMessage()));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> emailExceptionResponse(Exception ex){
        log.error("\nError en la aplicacion",ex);;
        return ResponseEntity.badRequest().body(new Response(HttpStatus.INTERNAL_SERVER_ERROR.value(), "Error inesperado"));
    }
}
