package com.example.demo.service;

import com.example.demo.domain.GroupInfo;
import com.example.demo.dto.GroupInfoDto;
import com.example.demo.support.GroupInfoSupport;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class GroupInfoService {

    private final GroupInfoSupport groupInfoSupport;

    @Transactional
    public GroupInfoDto.Response createGroupInfo(GroupInfoDto.Request request) {
        GroupInfo newGroup = GroupInfo.builder()
                .groupName(request.getGroupName())
                .build();
        GroupInfo saved = groupInfoSupport.save(newGroup);
        return GroupInfoDto.Response.from(saved);
    }

    @Transactional(readOnly = true)
    public GroupInfoDto.Response getGroupInfo(Long id) {
        GroupInfo groupInfo = groupInfoSupport.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid GroupInfo ID: " + id));
        return GroupInfoDto.Response.from(groupInfo);
    }

    @Transactional(readOnly = true)
    public List<GroupInfoDto.Response> getAllGroupInfos() {
        return groupInfoSupport.findAll().stream()
                .map(GroupInfoDto.Response::from)
                .collect(Collectors.toList());
    }

    @Transactional
    public Long updateGroupInfo(Long id, GroupInfoDto.Request request) {
        groupInfoSupport.update(id, request.getGroupName());
        return id;
    }

    @Transactional
    public void deleteGroupInfo(Long id) {
        groupInfoSupport.delete(id);
    }
}
