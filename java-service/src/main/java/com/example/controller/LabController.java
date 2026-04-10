package com.example.controller;

import com.example.service.QueryService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.Map;

@RestController
public class LabController {

    @GetMapping("/search")
    public Map<String, String> search(@RequestParam String name) {
        String q = QueryService.unsafeQuery(name);
        return Map.of("query", q);
    }

    @GetMapping("/fetch")
    public Map<String, String> fetch(@RequestParam String url) throws Exception {
        try (BufferedReader in = new BufferedReader(new InputStreamReader(new URL(url).openStream()))) {
            return Map.of("status", "ok");
        }
    }

    @GetMapping("/run")
    public Map<String, String> run(@RequestParam String cmd) throws Exception {
        Runtime.getRuntime().exec(cmd);
        return Map.of("status", "started");
    }
}
