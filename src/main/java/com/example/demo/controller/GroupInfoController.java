package com.example.demo.controller;

import com.example.demo.dto.GroupInfoDto;
import com.example.demo.service.GroupInfoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/group-infos")
@RequiredArgsConstructor
public class GroupInfoController {

    private final GroupInfoService groupInfoService;

    @PostMapping
    public ResponseEntity<GroupInfoDto.Response> createGroupInfo(@RequestBody GroupInfoDto.Request request) {
        return ResponseEntity.ok(groupInfoService.createGroupInfo(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<GroupInfoDto.Response> getGroupInfo(@PathVariable Long id) {
        return ResponseEntity.ok(groupInfoService.getGroupInfo(id));
    }

    @GetMapping
    public ResponseEntity<List<GroupInfoDto.Response>> getAllGroupInfos() {
        return ResponseEntity.ok(groupInfoService.getAllGroupInfos());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Long> updateGroupInfo(@PathVariable Long id, @RequestBody GroupInfoDto.Request request) {
        return ResponseEntity.ok(groupInfoService.updateGroupInfo(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGroupInfo(@PathVariable Long id) {
        groupInfoService.deleteGroupInfo(id);
        return ResponseEntity.ok().build();
    }
}
