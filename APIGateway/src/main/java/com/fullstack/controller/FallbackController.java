package com.fullstack.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FallbackController {

    @GetMapping("/customerfallback")
    public ResponseEntity<String> customerFallBack(){
        return new ResponseEntity<>("Customer Service is down Please Wait!!!!!", HttpStatus.SERVICE_UNAVAILABLE);
    }
    @GetMapping("/productfallback")
    public ResponseEntity<String> productFallBack(){
        return new ResponseEntity<>("Product Service is down Please Wait!!!!!", HttpStatus.SERVICE_UNAVAILABLE);
    }

}
