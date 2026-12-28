package com.ayman.personal_knowledge_system.rest;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
public class HelloController {
    

    @GetMapping("/")
    public String index() {
        return "Hello PKS";
    }
    
}
