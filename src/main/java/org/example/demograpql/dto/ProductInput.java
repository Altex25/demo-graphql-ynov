package org.example.demograpql.dto;

public record ProductInput(String name, String description, double price, Integer stock, Long categoryId) {
}
