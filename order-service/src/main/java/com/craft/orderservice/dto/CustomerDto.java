package com.craft.orderservice.dto;

// shape of the JSON that the Customer Service returns
public record CustomerDto(String id, String name, String email) {
}