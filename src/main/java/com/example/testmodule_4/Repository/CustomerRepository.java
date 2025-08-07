package com.example.testmodule_4.Repository;

import com.example.testmodule_4.Domain.Customer;
import com.example.testmodule_4.Domain.Transaction;
import org.springframework.data.domain.Example;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {

    List<Customer> findAll();

}
