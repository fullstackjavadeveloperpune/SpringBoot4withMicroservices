package com.fullstack.service;

import com.fullstack.entity.Customer;
import com.fullstack.repository.CustomerRepository;
import com.fullstack.vo.Product;
import com.fullstack.vo.ResponseVO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomerService implements ICustomerService {

    private final CustomerRepository customerRepository;

    private final ProductClient productClient;


    @Override
    public Customer save(Customer customer) {
        return customerRepository.save(customer);
    }

    @Override
    public ResponseVO findById(long custId) {

        ResponseVO responseVO = new ResponseVO();

        Customer customer = customerRepository.findById(custId).orElseThrow(() -> new RuntimeException("Customer Id Does Not Exist"));
        responseVO.setCustomer(customer);

        Product product = productClient.findById(customer.getProductId());

        responseVO.setProduct(product);
        return responseVO;
    }
}
