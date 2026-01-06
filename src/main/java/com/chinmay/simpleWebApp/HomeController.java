package com.chinmay.simpleWebApp;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @RequestMapping("/")
    public String welcomeMessage(){
        return "Welcome to the web application";
    }

    @RequestMapping("/about")
    public String aboutMessage(){
        return "We don't build, we innovate";
    }
}
