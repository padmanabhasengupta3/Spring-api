package com.padmanabha.blog.rest.api.service;

import com.padmanabha.blog.rest.api.entity.Comment;
import java.util.List;

public interface CommentService {
    Comment createComment(Long postId, Comment comment);

    List<Comment> getCommentByPostId(Long postId);

    Comment getCommentById(Long postId, Long commentId);

    Comment updateComment(Long postId, Long commentId, Comment commentRequest);

    void deleteComment(Long postId, Long commentId);
}