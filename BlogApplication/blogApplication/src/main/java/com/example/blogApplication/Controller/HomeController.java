package com.example.blogApplication.Controller;


import com.example.blogApplication.service.PostService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class HomeController {


private final PostService postService;


public HomeController(PostService postService) {
this.postService = postService;
}


@GetMapping("/")
public String home(Model model) {
model.addAttribute("posts", postService.findAll());
return "home";
}
}