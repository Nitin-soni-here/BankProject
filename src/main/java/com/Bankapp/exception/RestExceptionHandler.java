//package com.Bankapp.exception;
//
//import org.springframework.web.bind.annotation.*;
//import org.springframework.http.*;
//
//import static com.fasterxml.jackson.databind.type.LogicalType.Map;
//
//@RestControllerAdvice
//public class RestExceptionHandler {
//
//    @ExceptionHandler(Exception.class)
//    public ResponseEntity<Object> handleAll(Exception ex) {
//        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("error", ex.getMessage()));
//    }
//}
