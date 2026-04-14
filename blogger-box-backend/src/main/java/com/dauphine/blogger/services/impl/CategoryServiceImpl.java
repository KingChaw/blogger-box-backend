package com.dauphine.blogger.services.impl;

import com.dauphine.blogger.exceptions.CategoryAlreadyExistsException;
import com.dauphine.blogger.exceptions.CategoryNotFoundException;
import com.dauphine.blogger.models.Category;
import com.dauphine.blogger.models.Post;
import com.dauphine.blogger.repositories.CategoryRepository;
import com.dauphine.blogger.repositories.PostRepository;
import com.dauphine.blogger.services.CategoryService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final PostRepository postRepository;

    public CategoryServiceImpl(CategoryRepository categoryRepository, PostRepository postRepository) {
        this.categoryRepository = categoryRepository;
        this.postRepository = postRepository;
    }

    @Override
    public List<Category> getAll() {
        return categoryRepository.findAll();
    }

    @Override
    public List<Category> getAllByName(String name) {
        return categoryRepository.findAllByNameIgnoreCase(name);
    }

    @Override
    public Category getById(UUID id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new CategoryNotFoundException(id));
    }

    @Override
    public List<Post> getPostsByCategoryId(UUID id) {
        Category category = getById(id);
        return postRepository.findAllByCategoryIdOrderByCreatedDateDesc(category.getId());
    }

    @Override
    public Category create(String name) {
        String normalizedName = name.trim();

        categoryRepository.findByNameIgnoreCase(normalizedName)
                .ifPresent(existingCategory -> {
                    throw new CategoryAlreadyExistsException(normalizedName);
                });

        Category category = new Category(normalizedName);
        return categoryRepository.save(category);
    }

    @Override
    public Category updateName(UUID id, String name) {
        Category existingCategory = getById(id);
        String normalizedName = name.trim();

        categoryRepository.findByNameIgnoreCase(normalizedName)
                .ifPresent(categoryWithSameName -> {
                    if (!categoryWithSameName.getId().equals(id)) {
                        throw new CategoryAlreadyExistsException(normalizedName);
                    }
                });

        existingCategory.setName(normalizedName);
        return categoryRepository.save(existingCategory);
    }

    @Override
    public void deleteById(UUID id) {
        Category category = getById(id);
        categoryRepository.delete(category);
    }
}