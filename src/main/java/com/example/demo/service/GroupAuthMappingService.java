package com.example.demo.service;

import com.example.demo.domain.AuthGroup;
import com.example.demo.domain.GroupAuthMapping;
import com.example.demo.domain.GroupInfo;
import com.example.demo.dto.GroupAuthMappingDto;
import com.example.demo.support.AuthGroupSupport;
import com.example.demo.support.GroupAuthMappingSupport;
import com.example.demo.support.GroupInfoSupport;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class GroupAuthMappingService {

    private final GroupAuthMappingSupport groupAuthMappingSupport;
    private final GroupInfoSupport groupInfoSupport;
    private final AuthGroupSupport authGroupSupport;

    @Transactional
    public GroupAuthMappingDto.Response createMapping(GroupAuthMappingDto.Request request) {
        GroupInfo groupInfo = groupInfoSupport.findById(request.getGroupId())
                .orElseThrow(() -> new IllegalArgumentException("Invalid Group ID"));
        AuthGroup authGroup = authGroupSupport.findById(request.getAuthGroupId())
                .orElseThrow(() -> new IllegalArgumentException("Invalid Auth ID"));

        GroupAuthMapping mapping = GroupAuthMapping.builder()
                .groupInfo(groupInfo)
                .authGroup(authGroup)
                .build();

        GroupAuthMapping saved = groupAuthMappingSupport.save(mapping);
        return GroupAuthMappingDto.Response.from(saved);
    }

    @Transactional(readOnly = true)
    public GroupAuthMappingDto.Response getMapping(Long id) {
        GroupAuthMapping mapping = groupAuthMappingSupport.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid Mapping ID: " + id));
        return GroupAuthMappingDto.Response.from(mapping);
    }

    @Transactional(readOnly = true)
    public List<GroupAuthMappingDto.Response> getAllMappings() {
        return groupAuthMappingSupport.findAll().stream()
                .map(GroupAuthMappingDto.Response::from)
                .collect(Collectors.toList());
    }

    @Transactional
    public Long updateMapping(Long id, GroupAuthMappingDto.Request request) {
        groupAuthMappingSupport.update(id, request.getGroupId(), request.getAuthGroupId());
        return id;
    }

    @Transactional
    public void deleteMapping(Long id) {
        groupAuthMappingSupport.delete(id);
    }
}
