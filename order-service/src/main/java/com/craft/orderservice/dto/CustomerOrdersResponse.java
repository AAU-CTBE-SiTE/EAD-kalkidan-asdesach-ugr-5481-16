package com.craft.orderservice.dto;

import com.craft.orderservice.model.CustomerOrder;

import java.util.List;

// customer (from MongoDB, via Customer Service) + orders (from MySQL)
public record CustomerOrdersResponse(CustomerDto customer, List<CustomerOrder> orders) {
}