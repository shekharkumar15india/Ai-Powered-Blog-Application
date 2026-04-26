package com.example.blogApplication.service;




import com.example.blogApplication.model.Post;
import com.example.blogApplication.repository.PostRepository;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.Optional;


@Service
public class PostService {


private final PostRepository postRepository;


public PostService(PostRepository postRepository) {
this.postRepository = postRepository;
}


public Post save(Post post) { return postRepository.save(post); }
public List<Post> findAll() { return postRepository.findAll(); }
public Optional<Post> findById(Long id) { return postRepository.findById(id); }
public void deleteById(Long id) { postRepository.deleteById(id); }
}
