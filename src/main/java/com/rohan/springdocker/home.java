package com.rohan.springdocker;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class home {

    @GetMapping("/home")
    public String home(){
        return "HelloWorld";
    }
    
}
