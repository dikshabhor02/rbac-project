package com.example.rbac.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class TestController {

    @GetMapping("/user/test")
    public String userAccess() {
        return "USER access successful";
    }

    @GetMapping("/admin/test")
    public String adminAccess() {
        return "ADMIN access successful";
    }
}

