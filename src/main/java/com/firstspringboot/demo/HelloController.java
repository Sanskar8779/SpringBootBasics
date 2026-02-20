package com.firstspringboot.demo;

import org.springframework.web.bind.annotation.*;

@RestController
public class HelloController {
    //Only {name} is dynamic
    @GetMapping("/hello/{name}/show")
    public HelloResponse hello(@PathVariable String name) {
        return new HelloResponse("Hello, " + name + "!");
    }

    @PostMapping("/hello")
    public HelloResponse helloPost(@RequestBody String name) {
        return new HelloResponse("Hello " + name + "!");
    }
}
