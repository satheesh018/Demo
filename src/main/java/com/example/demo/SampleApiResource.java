package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SampleApiResource {
    @GetMapping("/")
    public String welcome() {
        String message = "🎉 Happy New Year 2027! 🎉\n\n"
                + "Thank you for being such a wonderful friend. 🤗 "
                + "Your kindness and your smile made this year so much brighter. 🌟\n\n"
                + "I hope the new year brings you good health, happy surprises, "
                + "and everything you've been wishing for. 💫\n\n"
                + "Here's to more laughs and good memories together! 🥂😊";
        return message;
    }

    @GetMapping("/hello")
    public String hello() {
        return "Hey this is running through CI/CD";
    }
}
