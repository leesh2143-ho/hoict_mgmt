package com.hoict.groupware.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class ViewController {

    @GetMapping("/")
    public String index() {
        return "redirect:/user/list"; // 기본 페이지를 사용자 목록으로 리다이렉트
    }

    @RequestMapping("/user/list")
    public String userList() {
        return "user/list";
    }

    @RequestMapping("/user/form")
    public String userForm() {
        return "user/form";
    }
}
