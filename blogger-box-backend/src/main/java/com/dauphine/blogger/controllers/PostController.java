package com.dauphine.blogger.controllers;

import com.dauphine.blogger.dto.PostRequest;
import com.dauphine.blogger.models.Post;
import com.dauphine.blogger.services.PostService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/v1/posts")
@Tag(name = "Post API", description = "Endpoints for managing posts")
public class PostController {

    private final PostService service;
    public PostController(PostService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Get all posts", description = "Returns all posts ordered by creation date, or filters by title/content")
    public ResponseEntity<List<Post>> getAll(@RequestParam(required = false) String value) {
        if (value != null && !value.isBlank()) {
            return ResponseEntity.ok(service.getAllByTitleOrContent(value));
        }

        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get post by id", description = "Returns a post by its id")
    public ResponseEntity<Post> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    @Operation(summary = "Create post", description = "Creates a new post")
    public ResponseEntity<Post> create(@RequestBody PostRequest request) {
        Post createdPost = service.create(request.title(), request.content(), request.categoryId());

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(createdPost);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update post", description = "Updates an existing post")
    public ResponseEntity<Post> update(@PathVariable UUID id, @RequestBody PostRequest request) {
        return ResponseEntity.ok(service.update(id, request.title(), request.content(), request.categoryId()));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete post", description = "Deletes a post by its id")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}