package com.example.BasicAuth.controller;

import com.example.BasicAuth.model.AuthenticatedUser;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user/greet")
public class GreetController {
    @GetMapping
    public String greet(){
        //hme security context holder ko user se lena hoga
        AuthenticatedUser user = (AuthenticatedUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return "hi"+ user.getUsername() + ",you are allowed";
    }
@GetMapping("/welcome")
    public String Welcome(){
        return "this is welcome page and please check your email";
}
}
