package com.chanith.Learning.Management.System.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/lms")
public class EnrollmentController {

    @GetMapping
    public String Hello(){
        return "Hello World";
    }
}
