package com.postmanagement.controller;

import com.postmanagement.model.Post;
import com.postmanagement.model.Tag;
import com.postmanagement.model.User;
import com.postmanagement.service.PostService;
import com.postmanagement.service.TagService;
import com.postmanagement.service.UserService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Controller
@AllArgsConstructor
public class PostController {
    private final PostService postService;
    private final TagService tagService;
    private final UserService userService;

    @GetMapping("/posts")
    public String getAllPost(Model model){
        List<Post> posts = this.postService.getAllPost();
        model.addAttribute("posts",posts);

        return "/post/posts";
    }

    @GetMapping("/create-post")
    public String getCreatePost(Model model){
        model.addAttribute("post",new Post());
        return "/post/create-post";
    }

    @PostMapping("/create-post")
    public String createPost(@Valid @ModelAttribute Post post,BindingResult bindingResult ,@RequestParam String tagsInput, Authentication authentication){

        User user = this.userService.findUserByEmail(authentication.getName());
        post.setUser(user);

        if (bindingResult.hasErrors()){
            return "/post/create-post";
        }
        this.postService.CreatePost(tagsInput,post);

        return "redirect:/posts";
    }

    @GetMapping("/update-post/{id}")
    public String updatePost(@PathVariable long id,Model model){

        Post post = this.postService.getPostById(id);

//        Chuyển ListTag qua thành dạng mảng String

        List<String> stringList = post.getTags().stream().map(tag -> tag.getName()).collect(Collectors.toList());

        String tags = String.join(",",stringList);

        model.addAttribute("post",post);
        model.addAttribute("tagList",tags);


        return "/post/update-post";
    }

    @PostMapping("/update-post")
    public String updatePost(@Valid @ModelAttribute Post post ,BindingResult bindingResult,Model model , @RequestParam String tagList){
        if (bindingResult.hasErrors()) {
            model.addAttribute("post",post);
            model.addAttribute("tagList",tagList);
            System.out.println(post.getId());
            return "/post/update-post";
        }
        this.postService.updatePost(tagList,post);
        return "redirect:/posts";
    }

    @PostMapping("/delete-post/{id}")
    public String deletePost(@PathVariable long id){
        this.postService.deletePost(id);
        return "redirect:/posts";
    }


//    @PostMapping("/delete-post/{id}")
//    public String deletePost(@PathVariable long id){
//
//        return "redirect:/posts";
//    }


}
