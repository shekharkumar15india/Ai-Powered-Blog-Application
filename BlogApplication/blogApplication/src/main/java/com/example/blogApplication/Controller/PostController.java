package com.example.blogApplication.Controller;


import com.example.blogApplication.model.Post;
import com.example.blogApplication.model.User;
import com.example.blogApplication.service.PostService;
import com.example.blogApplication.repository.UserRepository;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;


@Controller
@RequestMapping("/posts")
public class PostController {


private final PostService postService;
private final UserRepository userRepository;


public PostController(PostService postService, UserRepository userRepository) {
this.postService = postService;
this.userRepository = userRepository;
}


@GetMapping("/create")
public String showCreateForm(Model model) {
model.addAttribute("post", new Post());
return "create_post";
}


@PostMapping("/create")
public String createPost(@ModelAttribute Post post, @AuthenticationPrincipal UserDetails userDetails) {
if (userDetails != null) {
User author = userRepository.findByUsername(userDetails.getUsername()).orElse(null);
post.setAuthor(author);
}
postService.save(post);
return "redirect:/";
}


@GetMapping("/{id}")
public String viewPost(@PathVariable Long id, Model model) {
postService.findById(id).ifPresent(p -> model.addAttribute("post", p));
return "view_post";
}


@GetMapping("/delete/{id}")
public String deletePost(@PathVariable Long id) {
postService.deleteById(id);
return "redirect:/";
}
// SHOW EDIT FORM
@GetMapping("/edit/{id}")
public String showEditForm(@PathVariable Long id, Model model) {
    Post post = postService.findById(id).orElse(null);
    model.addAttribute("post", post);
    return "edit_post";
}

// UPDATE POST
@PostMapping("/edit/{id}")
public String updatePost(@PathVariable Long id, @ModelAttribute Post postData) {

    Post existingPost = postService.findById(id).orElse(null);

    if (existingPost != null) {
        existingPost.setTitle(postData.getTitle());
        existingPost.setContent(postData.getContent());
        postService.save(existingPost);
    }

    return "redirect:/posts/" + id;
}


}

