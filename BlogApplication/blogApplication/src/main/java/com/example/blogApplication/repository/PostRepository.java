package com.example.blogApplication.repository;
import com.example.blogApplication.model.Post;
import org.springframework.data.jpa.repository.JpaRepository;


public interface PostRepository extends JpaRepository<Post, Long> {
}
