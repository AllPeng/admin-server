package org.example.admin.controller;

import org.example.admin.common.Result;
import org.example.admin.dto.ChangeDTO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {

    @GetMapping("/api/auth/health")
    public Result<String> health() {
        return Result.ok("admin-server is running");
    }

    @PostMapping
    public Result<String> health2(@RequestBody ChangeDTO dto) {
        return Result.ok(dto.toString());
    }
}
