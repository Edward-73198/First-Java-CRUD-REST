package com.edward.first_java_crud_rest.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class InfoController {

    @GetMapping("/api/info")
    public Map<String, String> getInfo() {

        Map<String, String> info = new HashMap<>();

        info.put("studentId", "73198");
        info.put("applicationName", "First Java CRUD REST");
        info.put("version", "1.0");

        return info;
    }
}