package org.work.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.work.Exception.CustomException.DuplicateItemException;
import org.work.Exception.CustomException.ResourceNotFoundException;
import org.work.Exception.ErrorModel.ErrorResponse;


//@RestControllerAdvice tells spring that here is exception handler
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(DuplicateItemException.class)
public ResponseEntity<ErrorResponse> duplicateHandler(DuplicateItemException duplicateItemException,
                                                      WebRequest webRequest){
ErrorResponse response =  new ErrorResponse(webRequest.getDescription(false),
                                    "Duplicate Item found",duplicateItemException.getMessage());
return new ResponseEntity<>(response,HttpStatus.CONFLICT);
}

@ExceptionHandler(ResourceNotFoundException.class)
public ResponseEntity<ErrorResponse> resourceNotFound(ResourceNotFoundException re, WebRequest webRequest){
    ErrorResponse response = new ErrorResponse(webRequest.getDescription(false),
            "Item not found", re.getMessage());
    return new ResponseEntity<>(response,HttpStatus.NOT_FOUND);
}

}
