package com.mrunali.responsewrapper;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public class ResponseUtility {

	public static ResponseEntity<MyResponseWrapper> universalResponse(String message, Object data, HttpStatus httpStatus) {

        MyResponseWrapper response = new MyResponseWrapper(message, data);
        
        return new ResponseEntity<>(response, httpStatus);
    }
}
