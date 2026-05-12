package com.udemycourse.springboot.lab11.Controller;


import com.udemycourse.springboot.lab11.Api.ApiResponse;
import com.udemycourse.springboot.lab11.Model.Post;
import com.udemycourse.springboot.lab11.Service.PostService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/v1/posts")
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllPosts() {
        return ResponseEntity.status(200).body(postService.getAllPosts());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addPost(@RequestBody @Valid Post post, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }

        postService.addPost(post);
        return ResponseEntity.status(200).body(new ApiResponse("Post added successfully"));
    }

    @PutMapping("/update/{postId}")
    public ResponseEntity<?> updatePost(@PathVariable Integer postId, @RequestBody @Valid Post post, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }

        postService.updatePost(postId, post);
        return ResponseEntity.status(200).body(new ApiResponse("Post updated successfully"));
    }

    @DeleteMapping("/delete/{postId}")
    public ResponseEntity<?> deletePost(@PathVariable Integer postId) {
        postService.deletePost(postId);
        return ResponseEntity.status(200).body(new ApiResponse("Post deleted successfully"));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getPostsByUserId(@PathVariable Integer userId) {
        return ResponseEntity.status(200).body(postService.getPostsByUserId(userId));
    }

    @GetMapping("/category/{categoryId}")
    public ResponseEntity<?> getPostsByCategoryId(@PathVariable Integer categoryId) {
        return ResponseEntity.status(200).body(postService.getPostsByCategoryId(categoryId));
    }

    @GetMapping("/title/{title}")
    public ResponseEntity<?> getPostByTitle(@PathVariable String title) {
        return ResponseEntity.status(200).body(postService.getPostByTitle(title));
    }

    @GetMapping("/before/{date}")
    public ResponseEntity<?> getPostsBeforeDate(@PathVariable LocalDate date) {
        return ResponseEntity.status(200).body(postService.getPostsBeforeDate(date));
    }

    @GetMapping("/after/{date}")
    public ResponseEntity<?> getPostsAfterDate(@PathVariable LocalDate date) {
        return ResponseEntity.status(200).body(postService.getPostsAfterDate(date));
    }
}
