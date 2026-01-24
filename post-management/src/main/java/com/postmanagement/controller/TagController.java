package com.postmanagement.controller;

import com.postmanagement.model.Tag;
import com.postmanagement.service.TagService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
@AllArgsConstructor
public class TagController {
    private  final TagService tagService;

    @GetMapping("/tags")
    public String getAllTag(Model model){
        List<Tag> tags = this.tagService.getAllTag();
        model.addAttribute("tags",tags);
        return "/tag/tags";
    }

    @GetMapping("/create-tag")
    public String getCreateTagPage(Model model){
        model.addAttribute("tag",new Tag());
        return "/tag/create-tag";
    }

    @PostMapping("create-tag")
    public String CreateTag(@Valid @ModelAttribute Tag tag, BindingResult bindingResult){
        if (bindingResult.hasErrors()) {
            return "/tag/create-tag";
        }
        this.tagService.createTag(tag);
        return "redirect:/tags";
    }

    @GetMapping("/update-tag/{id}")
    public String getUpdateTagPage(@PathVariable long id, Model model){
        Tag tag = this.tagService.findTagById(id);
        model.addAttribute("tag",tag);
        return "tag/update-tag";
    }

    @PostMapping("/update-tag")
    public String UpdateTag(@Valid @ModelAttribute Tag tag,BindingResult bindingResult ,Model model){
        if (bindingResult.hasErrors()){
            model.addAttribute("tag",tag);
            return "/tag/update-tag";
        }
        this.tagService.updateTag(tag);
        return ("redirect:/tags");
    }

    @PostMapping("/detele-tag/{id}")
    public String deleteTag(@PathVariable long id){
        this.tagService.deleteTagByID(id);
        return "redirect:/tags";
    }
}
