package com.basics.basics.controllers;

import com.basics.basics.model.Customer;
import com.basics.basics.service.CustomerService;
import com.basics.basics.utils.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
public class CustomerController {
    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping("/create-cutomer")
    public ResponseHelper<Customer> createCustomer(@RequestBody Customer customer) {
        return ResponseHelper.success(customerService.save(customer), "Customer Created");
    }

    @GetMapping("/get-cutomer")
    public ResponseHelper<PaginationResponse<Customer>> getCustomer(
            int page,
            int limit

    ) {
        List<Customer> customers = customerService.getAll();

        PaginationResponse<Customer> pageResponse = new PaginationResponse<>(
                customers,
                page,
                limit,
                customers.size(),
                customers.size());
        return ResponseHelper.page(pageResponse, "Saved");
    }
    @GetMapping("/get-single-customer/{id}")
        public ResponseHelper<Customer> getSingleCustomer(@PathVariable Long id) {
        return ResponseHelper.success(customerService.getById(id), "Customer Created");
    }
}
