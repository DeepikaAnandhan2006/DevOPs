package com.devops.devops.controller;


import com.devops.devops.service.SumService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController

public class SumController {


    @Autowired
    private SumService service;

    @GetMapping("/sum")
    public int sum(@RequestParam int a, @RequestParam int b) {
        return service.add(a, b);
    }

}
