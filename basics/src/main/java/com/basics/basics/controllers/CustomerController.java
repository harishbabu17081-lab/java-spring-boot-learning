package com.basics.basics.controllers;

import java.util.Map;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.basics.basics.model.Customer;
import com.basics.basics.service.CustomerService;
import com.basics.basics.utils.CustomerJwtUtil;
import com.basics.basics.utils.PaginationResponse;
import com.basics.basics.utils.ResponseHelper;
import org.springframework.web.bind.annotation.PutMapping;


@RestController
@RequestMapping("/customer")
public class CustomerController {
    private final CustomerService customerService;
    private final CustomerJwtUtil jwtUtil;

    public CustomerController(CustomerService customerService, CustomerJwtUtil jwtUtil) {
        this.customerService = customerService;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/login")
    public ResponseHelper<String> login(@RequestBody Map<String, String> body) {
        System.out.println("Login request received with body: " + body);
        String email = body.get("email");
        Optional<Customer> customerOpt = customerService.getByEmail(email);
        if (customerOpt.isEmpty()) {
            return ResponseHelper.error("Customer not found");
        }
        Customer customer = customerOpt.get();
        String token = jwtUtil.generateToken(customer.getId());
        return  ResponseHelper.success(token, "Login successful");
    }

    @PostMapping("/create-customer")
    public ResponseHelper<Customer> createCustomer(@RequestBody Customer customer) {
        return ResponseHelper.success(customerService.save(customer), "Customer Created");
    }

    @GetMapping("/get-customer")
    public ResponseHelper<PaginationResponse<Customer>> getCustomer(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int limit

    ) {
        int pageIndex = page - 1;
        Pageable pageable = PageRequest.of(pageIndex, limit);
        Page<Customer> customerPage = customerService.getAll(pageable);
        PaginationResponse<Customer> pageResponse = new PaginationResponse<>(
                customerPage.getContent(),
                page,
                limit,
                customerPage.getTotalElements(),
                customerPage.getTotalPages());
        return ResponseHelper.page(pageResponse, "fetched successfully");
    }

    @GetMapping("/get-single-customer/{id}")
    public ResponseHelper<Customer> getSingleCustomer(@PathVariable Long id) {
        return ResponseHelper.success(customerService.getById(id), "Customer Created");
    }
    @PutMapping("/update-customer/{id}")
    public ResponseHelper<Customer> updateCustomer(@PathVariable Long id, @RequestBody Customer entity) {
            customerService.update(id, entity);        
        return ResponseHelper.success(entity, "Customer updated");
    }
}
