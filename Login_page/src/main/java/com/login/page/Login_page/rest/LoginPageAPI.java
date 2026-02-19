package com.login.page.Login_page.rest;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LoginPageAPI {

    @PostMapping("/login")
    public Void login() {

        return null;
    }
}
