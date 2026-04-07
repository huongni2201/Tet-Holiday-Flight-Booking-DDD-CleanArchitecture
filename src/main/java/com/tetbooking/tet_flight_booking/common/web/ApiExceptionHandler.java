package com.tetbooking.tet_flight_booking.common.web;

import com.tetbooking.tet_flight_booking.common.domain.exception.BaseException;
import com.tetbooking.tet_flight_booking.common.domain.exception.ErrorCode;
import com.tetbooking.tet_flight_booking.common.web.dto.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ApiExceptionHandler {

  @ExceptionHandler(BaseException.class)
  public ResponseEntity<ErrorResponse> handleBase(BaseException ex) {
    HttpStatus status =
        ErrorCode.FLIGHT_NOT_FOUND.getCode().equals(ex.getErrorCode())
            ? HttpStatus.NOT_FOUND
            : HttpStatus.BAD_REQUEST;
    return ResponseEntity.status(status).body(new ErrorResponse(ex.getErrorCode(), ex.getMessage()));
  }

  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<ErrorResponse> handleValidation(MethodArgumentNotValidException ex) {
    String msg =
        ex.getBindingResult().getFieldErrors().stream()
            .findFirst()
            .map(fe -> fe.getField() + ": " + fe.getDefaultMessage())
            .orElse("Validation failed");
    return ResponseEntity.badRequest()
        .body(new ErrorResponse("VALIDATION_ERROR", msg));
  }
}
