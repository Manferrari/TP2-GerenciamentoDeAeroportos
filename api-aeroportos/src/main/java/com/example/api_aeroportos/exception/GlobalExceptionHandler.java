package com.example.api_aeroportos.exception;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.ValidationException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(AeroportoNaoEncontradoException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handleNotFound(AeroportoNaoEncontradoException ex) {
        return new ErrorResponse(404, ex.getMessage());
    }

    @ExceptionHandler({ValidationException.class, IllegalArgumentException.class})
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse handleBadRequest(RuntimeException ex) {
        return new ErrorResponse(400, ex.getMessage());
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorResponse handleConflict(DataIntegrityViolationException ex) {
        return new ErrorResponse(409, ex.getMessage());
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ErrorResponse handleAll(Exception ex) {
        return new ErrorResponse(500, "Erro interno: " + ex.getMessage());
    }

    public static class ErrorResponse {
        private int status;
        private String message;
        public ErrorResponse() {}
        public ErrorResponse(int status, String message) {
            this.status = status; this.message = message;
        }
        public int getStatus() { return status; }
        public String getMessage() { return message; }
        public void setStatus(int status) { this.status = status; }
        public void setMessage(String message) { this.message = message; }
    }
}
