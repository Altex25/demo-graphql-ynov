package org.example.demograpql.service;

import lombok.RequiredArgsConstructor;
import org.example.demograpql.dto.ProductInput;
import org.example.demograpql.entity.Product;
import org.example.demograpql.exception.NotFoundException;
import org.example.demograpql.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryService categoryService;

    public List<Product> findAll() {
        return productRepository.findAll();
    }

    public Product findById(Long id) {
        return productRepository.findById(id).orElseThrow(() -> new NotFoundException("Product", id));
    }

    public List<Product> findByCategory(Long categoryId) {
        return productRepository.findByCategoryId(categoryId);
    }

    public Product create(ProductInput input) {
        return productRepository.save(Product.builder()
                .name(input.name())
                .description(input.description())
                .price(input.price())
                .stock(input.stock())
                .category(categoryService.findById(input.categoryId()))
                .build());
    }

    public Product update(Long id, ProductInput input) {
        Product product = findById(id);
        product.setName(input.name());
        product.setDescription(input.description());
        product.setPrice(input.price());
        product.setStock(input.stock());
        product.setCategory(categoryService.findById(input.categoryId()));
        return productRepository.save(product);
    }

    public boolean delete(Long id) {
        findById(id);
        productRepository.deleteById(id);
        return true;
    }
}
