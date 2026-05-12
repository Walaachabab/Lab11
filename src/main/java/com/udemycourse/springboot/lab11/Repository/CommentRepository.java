package com.udemycourse.springboot.lab11.Repository;


import com.udemycourse.springboot.lab11.Model.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CommentRepository extends JpaRepository<Comment, Integer>{

    Comment findCommentByCommentId(Integer commentId);

    // JPQL: Get comments by postId
    @Query("select c from Comment c where c.postId=?1")
    List<Comment> getCommentsByPostId(Integer postId);


    // JPQL: Get comments by userId
    @Query("select c from Comment c where c.userId=?1")
    List<Comment> getCommentsByUserId(Integer userId);

}
