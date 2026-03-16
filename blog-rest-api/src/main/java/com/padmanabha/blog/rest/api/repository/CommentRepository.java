package com.padmanabha.blog.rest.api.repository;
import com.padmanabha.blog.rest.api.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import com.padmanabha.blog.rest.api.entity.Comment;
import org.springframework.data.jpa.repository.Query;
import java.util.List;
public interface CommentRepository extends JpaRepository<Comment, Long> {
    List<Comment> findByPostId(Long postId);
}
