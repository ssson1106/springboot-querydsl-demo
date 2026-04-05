package com.example.demo.controller;

import com.example.demo.dto.AuthGroupDto;
import com.example.demo.service.AuthGroupService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/auth-groups")
@RequiredArgsConstructor
public class AuthGroupController {

    private final AuthGroupService authGroupService;

    @PostMapping
    public ResponseEntity<AuthGroupDto.Response> createAuthGroup(@RequestBody AuthGroupDto.Request request) {
        return ResponseEntity.ok(authGroupService.createAuthGroup(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AuthGroupDto.Response> getAuthGroup(@PathVariable Long id) {
        return ResponseEntity.ok(authGroupService.getAuthGroup(id));
    }

    @GetMapping
    public ResponseEntity<List<AuthGroupDto.Response>> getAllAuthGroups() {
        return ResponseEntity.ok(authGroupService.getAllAuthGroups());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Long> updateAuthGroup(@PathVariable Long id, @RequestBody AuthGroupDto.Request request) {
        return ResponseEntity.ok(authGroupService.updateAuthGroup(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAuthGroup(@PathVariable Long id) {
        authGroupService.deleteAuthGroup(id);
        return ResponseEntity.ok().build();
    }
}
