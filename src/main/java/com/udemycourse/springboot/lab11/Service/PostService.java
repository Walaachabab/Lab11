package com.udemycourse.springboot.lab11.Service;


import com.udemycourse.springboot.lab11.Api.ApiException;
import com.udemycourse.springboot.lab11.Model.Post;
import com.udemycourse.springboot.lab11.Repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PostService {
    private final PostRepository postRepository;

    // GET
    public List<Post> getAllPosts() {
        return postRepository.findAll();
    }

    // ADD
    public void addPost(Post post) {
        postRepository.save(post);
    }

    // UPDATE
    public void updatePost(Integer postId, Post post) {
        Post oldPost = postRepository.findPostByPostId(postId);

        if (oldPost == null) {
            throw new ApiException("Post not found");
        }

        oldPost.setCategoryId(post.getCategoryId());
        oldPost.setTitle(post.getTitle());
        oldPost.setContent(post.getContent());
        oldPost.setUserId(post.getUserId());
        oldPost.setPublishDate(post.getPublishDate());

        postRepository.save(oldPost);
    }

    // DELETE
    public void deletePost(Integer postId) {
        Post post = postRepository.findPostByPostId(postId);
        if (post == null) {
            throw new ApiException("Post not found");
        }
        postRepository.delete(post);
    }

/////////////Extra
    // Jpql: Get posts by userId
    public List<Post> getPostsByUserId(Integer userId) {

        List<Post> posts = postRepository.getPostsByUserId(userId);

        if (posts.isEmpty()) {
            throw new ApiException("No posts found");
        }

        return posts;
    }

    // Jpql: Get posts by categoryId
    public List<Post> getPostsByCategoryId(Integer categoryId) {

        List<Post> posts = postRepository.getPostsByCategoryId(categoryId);

        if (posts.isEmpty()) {
            throw new ApiException("No posts found");
        }

        return posts;
    }

    // Jpql: Get post by title
    public Post getPostByTitle(String title) {

        Post post = postRepository.getPostByTitle(title);

        if (post == null) {
            throw new ApiException("Post not found");
        }

        return post;
    }

    // Jpql: Get posts published before date
    public List<Post> getPostsBeforeDate(LocalDate date) {

        List<Post> posts = postRepository.getPostsBeforeDate(date);

        if (posts.isEmpty()) {
            throw new ApiException("No posts found");
        }

        return posts;
    }

    // Jpql: Get posts published after date
    public List<Post> getPostsAfterDate(LocalDate date) {

        List<Post> posts = postRepository.getPostsAfterDate(date);

        if (posts.isEmpty()) {
            throw new ApiException("No posts found");
        }

        return posts;
    }


















}