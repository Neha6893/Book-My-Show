package com.nym.BookMyShow.exception;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.util.Date;

@ControllerAdvice
public class GlobalExceptionhandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<?> resourceNotFoundException(ResourceNotFoundException ex, WebRequest req) {
        ErrorResponse errorDetails  = new ErrorResponse(new Date(), HttpStatus.NOT_FOUND.value(),"Not Found",ex.getMessage(),req.getDescription(false));

        return new ResponseEntity<>(errorDetails,HttpStatus.NOT_FOUND);
    }
    @ExceptionHandler(SeatNotAvailableException.class)
    public ResponseEntity<?> seatNotAvailableException(SeatNotAvailableException ex, WebRequest req) {
        ErrorResponse errorDetails  = new ErrorResponse(new Date(), HttpStatus.BAD_REQUEST.value(), "BAD REQUEST",ex.getMessage(),req.getDescription(false));

        return new ResponseEntity<>(errorDetails,HttpStatus.BAD_REQUEST);
    }
    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> globalExceptionalHandler(Exception ex, WebRequest req) {
        ErrorResponse errorDetails  = new ErrorResponse(new Date(), HttpStatus.INTERNAL_SERVER_ERROR.value(), "INTERNAL SERVER ERROR",ex.getMessage(),req.getDescription(false));

        return new ResponseEntity<>(errorDetails,HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
