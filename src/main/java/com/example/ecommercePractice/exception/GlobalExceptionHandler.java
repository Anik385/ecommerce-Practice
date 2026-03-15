package com.example.ecommercePractice.exception;
//handles errors globally.

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice  //@ControllerAdvice means: This class will handle exceptions for all controllers globally.
//Without it, every controller would need its own error handling like:
//
//try{
//   ...
//}catch(ResourceNotFoundException e){
//   ...
//}
//
//
//But with @ControllerAdvice, Spring automatically intercepts exceptions thrown from any controller.
public class GlobalExceptionHandler {
    @ExceptionHandler(ResourceNotFoundException.class) //This annotation tells Spring: “If a ResourceNotFoundException occurs anywhere in controllers, call this method.” So it binds the exception type to the method.
    public ResponseEntity<?> handleException(ResourceNotFoundException ex) {
        //ResponseEntity<?> → HTTP response object,  ex → the exception that occurred, So this method receives the thrown exception.
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
//Step 1 — Set HTTP Status HttpStatus.NOT_FOUND This means: HTTP Status Code: 404 Used when a resource does not exist.
//Example: GET /products/100 If product 100 doesn't exist → return 404.
// Step 2 — Response Body ex.getMessage()Gets the message from the exception.
    }
}
//@ControllerAdvice
//→ Makes this class a global exception handler
//
//@ExceptionHandler(ResourceNotFoundException.class)
//→ Runs this method whenever that exception occurs
//
//ResponseEntity.status(HttpStatus.NOT_FOUND)
//→ Sends 404 HTTP response
//
//ex.getMessage()
//→ Sends the exception message to the client