package com.example.demo.controller;

import com.example.demo.dto.GroupAuthMappingDto;
import com.example.demo.service.GroupAuthMappingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/group-auth-mappings")
@RequiredArgsConstructor
public class GroupAuthMappingController {

    private final GroupAuthMappingService groupAuthMappingService;

    @PostMapping
    public ResponseEntity<GroupAuthMappingDto.Response> createMapping(@RequestBody GroupAuthMappingDto.Request request) {
        return ResponseEntity.ok(groupAuthMappingService.createMapping(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<GroupAuthMappingDto.Response> getMapping(@PathVariable Long id) {
        return ResponseEntity.ok(groupAuthMappingService.getMapping(id));
    }

    @GetMapping
    public ResponseEntity<List<GroupAuthMappingDto.Response>> getAllMappings() {
        return ResponseEntity.ok(groupAuthMappingService.getAllMappings());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Long> updateMapping(@PathVariable Long id, @RequestBody GroupAuthMappingDto.Request request) {
        return ResponseEntity.ok(groupAuthMappingService.updateMapping(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMapping(@PathVariable Long id) {
        groupAuthMappingService.deleteMapping(id);
        return ResponseEntity.ok().build();
    }
}
