package com.azure.azuresample;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserControllerImpl {

    @GetMapping("/welcome/azure")
    public String getUser() {
        return "welcome to azure";

    }
}
