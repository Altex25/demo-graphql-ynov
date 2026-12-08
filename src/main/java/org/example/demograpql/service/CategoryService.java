package org.example.demograpql.service;

import lombok.RequiredArgsConstructor;
import org.example.demograpql.dto.CategoryInput;
import org.example.demograpql.entity.Category;
import org.example.demograpql.exception.NotFoundException;
import org.example.demograpql.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public List<Category> findAll() {
        return categoryRepository.findAll();
    }

    public Category findById(Long id) {
        return categoryRepository.findById(id).orElseThrow(() -> new NotFoundException("Category", id));
    }

    public Category create(CategoryInput input) {
        return categoryRepository.save(Category.builder()
                .name(input.name())
                .description(input.description())
                .build());
    }

    public Category update(Long id, CategoryInput input) {
        Category category = findById(id);
        category.setName(input.name());
        category.setDescription(input.description());
        return categoryRepository.save(category);
    }

    public boolean delete(Long id) {
        findById(id);
        categoryRepository.deleteById(id);
        return true;
    }
}
