package com.smartpark.exception;

import com.smartpark.DTO.Message;
import com.smartpark.DTO.TypeRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import static com.smartpark.constants.Constans.FAILED;
import static com.smartpark.constants.Constans.NOT_FOUND;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler({ResourceNotFoundException.class, ValidationException.class})
    public ResponseEntity<TypeRequest> handleNotFound(
            Exception ex) {

        TypeRequest response = new TypeRequest();
        response.setMessage(new Message(FAILED, ex.getMessage()));

        return ResponseEntity.ok()
                .body(response);
    }

}
