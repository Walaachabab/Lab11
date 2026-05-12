package com.udemycourse.springboot.lab11.Repository;


import com.udemycourse.springboot.lab11.Model.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface PostRepository extends JpaRepository<Post, Integer> {
    Post findPostByPostId(Integer postId);


    // Get posts by userId
    @Query("select p from Post p where p.userId=?1")
    List<Post> getPostsByUserId(Integer userId);

    // Get posts by categoryId
    @Query("select p from Post p where p.categoryId=?1")
    List<Post> getPostsByCategoryId(Integer categoryId);
 //   List<Post> findPostsByCategoryId(Integer categoryId);

    // Get post by title
    @Query("select p from Post p where p.title=?1")
    Post getPostByTitle(String title);
   // Post findPostByTitle(String title);
    // Get posts before date
    @Query("select p from Post p where p.publishDate<?1")
    List<Post> getPostsBeforeDate(LocalDate date);


    // Get posts after date
    @Query("select p from Post p where p.publishDate>?1")
    List<Post> getPostsAfterDate(LocalDate date);
}
