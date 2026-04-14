package com.dauphine.blogger.services;

import com.dauphine.blogger.models.Category;
import com.dauphine.blogger.models.Post;

import java.util.List;
import java.util.UUID;

public interface CategoryService {

    List<Category> getAll();

    List<Category> getAllByName(String name);

    Category getById(UUID id);

    List<Post> getPostsByCategoryId(UUID id);

    Category create(String name);

    Category updateName(UUID id, String name);

    void deleteById(UUID id);
}