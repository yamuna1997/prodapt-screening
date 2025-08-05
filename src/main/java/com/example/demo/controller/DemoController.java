package com.example.demo.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {

    @GetMapping("/remove")
    public ResponseEntity<String> removeFirstAndLast(@RequestParam String original) {
        if (original == null || original.length() < 2) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("String must have at least 2 characters");
        }

        if (original.length() == 2) {
            return ResponseEntity.ok("");
        }

        String modified = original.substring(1, original.length() - 1);
        return ResponseEntity.ok(modified);
    }
}
