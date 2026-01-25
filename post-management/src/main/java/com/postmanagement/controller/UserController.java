package com.postmanagement.controller;

import com.postmanagement.model.User;
import com.postmanagement.service.UserService;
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
public class UserController {

    private final UserService userService;

    @GetMapping("/users")
    public String getAllUser(Model model){
        List<User> users = this.userService.getAllUser();

        model.addAttribute("users",users);
        return "user/users";
    }

    @GetMapping("/create-user")
    public String getCreateUserPage(Model model){

        User user = new User();
        user.setPassword("123456");
        model.addAttribute("user",user);

        return "user/create-user";
    }

    @PostMapping("/create-user")
    public String CreateUser(@Valid @ModelAttribute User userInput, BindingResult bindingResult){

        if (bindingResult.hasErrors()){
            return "user/create-user";
        }
//        Sẽ kiêm tra điều khiện trùng email sau
        if (this.userService.isEmailExist(userInput.getEmail())) {
            bindingResult.rejectValue("email","email.exist","Email đã tồn tại");
            return "user/create-user";
        }

        this.userService.CreateUser(userInput);
        System.out.println("Thanh cong");
        return "redirect:/users";
    }

    @GetMapping("update-user/{id}")
    public String getUpdateUserPage(Model model, @PathVariable long id){
        User user = this.userService.findUserById(id);
        model.addAttribute("user",user);
        return "user/update-user";
    }

    @PostMapping("update-user")
    public String UpdateUser(@Valid @ModelAttribute User user,BindingResult bindingResult,Model model){

        if (bindingResult.hasErrors()) {
            model.addAttribute("user",user);
            return "user/update-user";
        }
        if (this.userService.isEmailExist(user.getEmail())){
            bindingResult.rejectValue("email","email.exits","email đã tồn tại");
            return "user/update-user";
        }

        this.userService.updateUser(user);
        return "redirect:/users";
    }
    @PostMapping("/delete-user/{id}")
    public String deleteUser(@PathVariable long id){
        this.userService.deleteUser(id);
        return "redirect:/users";
    }

}
