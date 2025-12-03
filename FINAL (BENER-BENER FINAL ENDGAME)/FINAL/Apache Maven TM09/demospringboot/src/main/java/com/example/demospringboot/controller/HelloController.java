package com.example.demospringboot.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class HelloController {

    @RequestMapping(value="/", method = RequestMethod.GET)
    @ResponseBody
    public String index() {
        return "Hello world wide web!";
    }

    @GetMapping("/home.html")
    public String home(){
        return "home.html";
    }

    @GetMapping("/pert1.html")
    public String pert1(){
        return "pert1.html";
    }
}
