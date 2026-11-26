package com.craft.customerservice.service;

import com.craft.customerservice.model.Customer;
import com.craft.customerservice.repository.CustomerRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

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

    public Customer getCustomerById(String id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer not found with id " + id));
    }

    public Customer createCustomer(Customer customer) {
        customer.setId(null); // let MongoDB generate the id
        return customerRepository.save(customer);
    }

    public Customer updateCustomer(String id, Customer updated) {
        Customer customer = getCustomerById(id);
        customer.setName(updated.getName());
        customer.setEmail(updated.getEmail());
        return customerRepository.save(customer);
    }

    public void deleteCustomer(String id) {
        Customer customer = getCustomerById(id);
        customerRepository.delete(customer);
    }
}