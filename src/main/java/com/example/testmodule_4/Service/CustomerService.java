package com.example.testmodule_4.Service;

import com.example.testmodule_4.Domain.Customer;
import com.example.testmodule_4.Domain.Transaction;
import com.example.testmodule_4.Repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

}
