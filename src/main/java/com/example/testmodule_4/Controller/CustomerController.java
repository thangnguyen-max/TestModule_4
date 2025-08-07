package com.example.testmodule_4.Controller;

import com.example.testmodule_4.Domain.Customer;
import com.example.testmodule_4.Domain.Transaction;
import com.example.testmodule_4.Service.CustomerService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

}
