package com.example.demo.controller;

import com.example.demo.dto.ExternalExposureGroupDto;
import com.example.demo.service.ExternalExposureGroupService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/external-exposure-groups")
@RequiredArgsConstructor
public class ExternalExposureGroupController {

    private final ExternalExposureGroupService externalExposureGroupService;

    @PostMapping
    public ResponseEntity<ExternalExposureGroupDto.Response> createExposure(@RequestBody ExternalExposureGroupDto.Request request) {
        return ResponseEntity.ok(externalExposureGroupService.createExposure(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ExternalExposureGroupDto.Response> getExposure(@PathVariable Long id) {
        return ResponseEntity.ok(externalExposureGroupService.getExposure(id));
    }

    @GetMapping
    public ResponseEntity<List<ExternalExposureGroupDto.Response>> getAllExposures() {
        return ResponseEntity.ok(externalExposureGroupService.getAllExposures());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Long> updateExposure(@PathVariable Long id, @RequestBody ExternalExposureGroupDto.Request request) {
        return ResponseEntity.ok(externalExposureGroupService.updateExposure(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteExposure(@PathVariable Long id) {
        externalExposureGroupService.deleteExposure(id);
        return ResponseEntity.ok().build();
    }
}
