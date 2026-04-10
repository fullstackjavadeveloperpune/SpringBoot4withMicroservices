package com.fullstack.service;

import com.fullstack.entity.Customer;
import com.fullstack.vo.ResponseVO;

public interface ICustomerService {

    Customer save(Customer customer);

    ResponseVO findById(long custId);
}
