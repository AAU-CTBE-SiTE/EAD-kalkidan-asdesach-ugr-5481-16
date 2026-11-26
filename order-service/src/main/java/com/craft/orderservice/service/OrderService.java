package com.craft.orderservice.service;

import com.craft.orderservice.dto.CustomerDto;
import com.craft.orderservice.dto.CustomerOrdersResponse;
import com.craft.orderservice.model.CustomerOrder;
import com.craft.orderservice.repository.CustomerOrderRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class OrderService {

    private final CustomerOrderRepository orderRepository;
    private final RestClient customerRestClient;

    public OrderService(CustomerOrderRepository orderRepository, RestClient customerRestClient) {
        this.orderRepository = orderRepository;
        this.customerRestClient = customerRestClient;
    }

    // Service-to-service call: ask the Customer Service for the customer
    private CustomerDto fetchCustomer(String customerId) {
        try {
            return customerRestClient.get()
                    .uri("/api/v1/customers/{id}", customerId)
                    .retrieve()
                    .body(CustomerDto.class);
        } catch (HttpClientErrorException.NotFound e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer not found with id " + customerId);
        } catch (ResourceAccessException e) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE, "Customer Service is not reachable");
        }
    }

    public List<CustomerOrder> getAllOrders() {
        return orderRepository.findAll();
    }

    public CustomerOrder createOrder(CustomerOrder order) {
        fetchCustomer(order.getCustomerId()); // the customer must exist
        order.setId(null);
        return orderRepository.save(order);
    }

    // The aim of the lab: customer details from MongoDB + their orders from MySQL
    public CustomerOrdersResponse getOrdersOfCustomer(String customerId) {
        CustomerDto customer = fetchCustomer(customerId);
        List<CustomerOrder> orders = orderRepository.findByCustomerId(customerId);
        return new CustomerOrdersResponse(customer, orders);
    }

    public void deleteOrder(Long id) {
        if (!orderRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Order not found with id " + id);
        }
        orderRepository.deleteById(id);
    }
}