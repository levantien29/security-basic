package com.example.People_Security.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {
    @GetMapping
    public String home(){
        return "Trang chinh - can dang nhap mi vao duoc";
    }

    @GetMapping("/user/info")
    public String user(){
        return "trang nguoi dung chi user-admin moi vao duoc";
    }

    @GetMapping("/user/profile")
    public String userprofile(){
        return "trang nguoi dung chi user-admin moi vao duoc";
    }

    @GetMapping("/admin/dashboard")
    public String admin(){
        return "Trang admin - chi admin moi vao duoc";
    }
}
