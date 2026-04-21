package com.example.springbootexercise;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;

@RestController
public class WelcomeController {

    @GetMapping("/name")
    public String myName(){
        String name = "Raghad Faisal";

        char ch = name.charAt(0);
        if(Character.isLetter(ch)){
            return name;
        }else{
            return "Name should start with letter";
        }
    }

    @GetMapping("/age")
    public String myAge(){
        int age = 24;

        if(age >= 18){
            return "You are Adult";
        }else{
            return "You are Underage";
        }
    }

    @GetMapping("/check")
    public String status(){
        return "Everything OK";
    }

    @GetMapping("/health")
    public String health(){
        return "Server health is up and running";
    }

    @GetMapping("/names")
    public String names(){
        String[] names = {"Hind","Ahmad","Ali","Naif","Rand"};

        return Arrays.toString(names);
    }
}
