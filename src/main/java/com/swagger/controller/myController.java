package com.swagger.controller;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class myController {

    @GetMapping("/user")
    public List<String> list(){
        return List.of("Hello","World", "how", "are", "you", "well");
    }
    @PostMapping("/user")
    public String post(@RequestParam String name){
        return "user created:: " +  name;
    }
}
