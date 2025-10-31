package com.example.c1tw.controller;

import com.example.c1tw.dto.RegisterRequest;
import com.example.c1tw.service.UserService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping({"/","/login"})
    public String loginPage() {
        return "login";
    }

    @GetMapping("/register")
    public String registerPage(Model model) {
        model.addAttribute("form", new RegisterRequest());
        return "register";
    }

    @PostMapping("/register")
    public String doRegister(@Valid RegisterRequest form,
                             BindingResult bindingResult,
                             Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("form", form);
            return "register";
        }
        if (userService.emailExists(form.getEmail())) {
            bindingResult.rejectValue("email", "exists", "Email đã tồn tại");
            model.addAttribute("form", form);
            return "register";
        }
        if (!form.getPassword().equals(form.getConfirmPassword())) {
            bindingResult.rejectValue("confirmPassword", "mismatch", "Mật khẩu nhập lại không khớp");
            model.addAttribute("form", form);
            return "register";
        }

        userService.createUser(form.getDisplayName(), form.getEmail(), form.getPassword());

        return "redirect:/login?registered";
    }
}
