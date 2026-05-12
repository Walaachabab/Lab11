package com.udemycourse.springboot.lab11.Service;


import com.udemycourse.springboot.lab11.Api.ApiException;
import com.udemycourse.springboot.lab11.Model.Comment;
import com.udemycourse.springboot.lab11.Repository.CommentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentService {
    private final CommentRepository commentRepository;

    // GET
    public List<Comment> getAllComments() {
        return commentRepository.findAll();
    }

    // ADD
    public void addComment(Comment comment) {
        commentRepository.save(comment);
    }

    // UPDATE
    public void updateComment(Integer commentId, Comment comment) {

        Comment oldComment = commentRepository.findCommentByCommentId(commentId);

        if (oldComment == null) {
            throw new ApiException("Comment not found");
        }

        oldComment.setUserId(comment.getUserId());
        oldComment.setPostId(comment.getPostId());
        oldComment.setContent(comment.getContent());
        oldComment.setCommentDate(comment.getCommentDate());

        commentRepository.save(oldComment);
    }

    // DELETE
    public void deleteComment(Integer commentId) {

        Comment comment = commentRepository.findCommentByCommentId(commentId);

        if (comment == null) {
            throw new ApiException("Comment not found");
        }
        commentRepository.delete(comment);
    }


    // JPQL: Get comments by postId
    public List<Comment> getCommentsByPostId(Integer postId) {

        List<Comment> comments = commentRepository.getCommentsByPostId(postId);

        if (comments.isEmpty()) {
            throw new ApiException("No comments found");
        }

        return comments;
    }

    // JPQL: Get comments by userId
    public List<Comment> getCommentsByUserId(Integer userId) {

        List<Comment> comments = commentRepository.getCommentsByUserId(userId);

        if (comments.isEmpty()) {
            throw new ApiException("No comments found");
        }

        return comments;
    }








}
