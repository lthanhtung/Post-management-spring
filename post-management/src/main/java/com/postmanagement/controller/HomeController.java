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
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@AllArgsConstructor
public class HomeController {

    private final UserService userService;

    @GetMapping("/login")
    public String login(){
        return "/auth/login";
    }
    @GetMapping("/register")
    public String registerUserPage(Model model){
        model.addAttribute("user",new User());

        return "/auth/register";
    }
    @PostMapping("/register")
    public String registerUser(@Valid @ModelAttribute User user, BindingResult bindingResult, @RequestParam String comfirmPassword, RedirectAttributes redirectAttributes){
//        check password và comfirm password
        if (!user.getPassword().equals(comfirmPassword)){
            bindingResult.rejectValue("password","password.notmatch","Mật khẩu xác nhận không khớp");
        }

        if (this.userService.isEmailExist(user.getEmail())){
            bindingResult.rejectValue("email","email.exist","Email đã tồn tại");
        }

        if (bindingResult.hasErrors()){
            return "/auth/register";
        }

        this.userService.RegisterUser(user);

        redirectAttributes.addFlashAttribute("registerSuccess","Đăng ký thành công");

        return "redirect:/login";
    }

    @GetMapping("/deny-access")
    public String denyAccessPage(){
        return "auth/deny-access";
    }


}
