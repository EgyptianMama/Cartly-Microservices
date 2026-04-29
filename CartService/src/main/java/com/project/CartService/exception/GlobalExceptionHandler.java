package com.project.CartService.exception;

import com.project.CartService.model.dto.ErrorResponse;
import org.springframework.http.HttpStatus; import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException; import org.springframework.web.bind.annotation.*; import org.springframework.web.context.request.WebRequest;
import java.time.Instant; import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidation(MethodArgumentNotValidException ex, WebRequest req) {
        String msg = ex.getBindingResult().getFieldErrors().stream().map(fe -> fe.getField()+": "+fe.getDefaultMessage()).collect(Collectors.joining(", "));
        return new ResponseEntity<>(ErrorResponse.builder().timestamp(Instant.now()).status(400).error("Validation Failed").message(msg).path(req.getDescription(false).replace("uri=","")).build(), HttpStatus.BAD_REQUEST);
    }
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ErrorResponse> handleRuntime(RuntimeException ex, WebRequest req) {
        return new ResponseEntity<>(ErrorResponse.builder().timestamp(Instant.now()).status(400).error("Bad Request").message(ex.getMessage()).path(req.getDescription(false).replace("uri=","")).build(), HttpStatus.BAD_REQUEST);
    }
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGeneral(Exception ex, WebRequest req) {
        return new ResponseEntity<>(ErrorResponse.builder().timestamp(Instant.now()).status(500).error("Internal Server Error").message(ex.getMessage()).path(req.getDescription(false).replace("uri=","")).build(), HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
