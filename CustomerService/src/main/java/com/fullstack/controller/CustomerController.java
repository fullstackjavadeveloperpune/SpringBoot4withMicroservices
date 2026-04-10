package com.fullstack.controller;

import com.fullstack.entity.Customer;
import com.fullstack.service.ICustomerService;
import com.fullstack.vo.ResponseVO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final ICustomerService customerService;

    @PostMapping("/save")
    public ResponseEntity<Customer> save(@RequestBody Customer customer) {
        return new ResponseEntity<>(customerService.save(customer), HttpStatus.CREATED);
    }

    @GetMapping("/findbyid/{custId}")
    public ResponseEntity<ResponseVO> findById(@PathVariable long custId) {
        return new ResponseEntity<>(customerService.findById(custId), HttpStatus.OK);
    }
}
