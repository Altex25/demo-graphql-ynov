package org.example.demograpql.dto;

public record ReviewInput(String author, String comment, int rating, Long productId) {
}
