package com.DV.Interceptor.Controller;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/student")
public class StudentController {


    @PostMapping
    public ResponseEntity<String> Create(){

        System.out.println("controller called");
        return ResponseEntity.ok("Student created");
    }
}
