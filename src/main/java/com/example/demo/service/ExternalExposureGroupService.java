package com.example.demo.service;

import com.example.demo.domain.ExternalExposureGroup;
import com.example.demo.domain.GroupAuthMapping;
import com.example.demo.dto.ExternalExposureGroupDto;
import com.example.demo.support.ExternalExposureGroupSupport;
import com.example.demo.support.GroupAuthMappingSupport;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ExternalExposureGroupService {

    private final ExternalExposureGroupSupport externalExposureGroupSupport;
    private final GroupAuthMappingSupport groupAuthMappingSupport;

    @Transactional
    public ExternalExposureGroupDto.Response createExposure(ExternalExposureGroupDto.Request request) {
        GroupAuthMapping mapping = groupAuthMappingSupport.findById(request.getMappingId())
                .orElseThrow(() -> new IllegalArgumentException("Invalid Mapping ID"));

        ExternalExposureGroup exposure = ExternalExposureGroup.builder()
                .groupAuthMapping(mapping)
                .displayName(request.getDisplayName())
                .build();

        ExternalExposureGroup saved = externalExposureGroupSupport.save(exposure);
        return ExternalExposureGroupDto.Response.from(saved);
    }

    @Transactional(readOnly = true)
    public ExternalExposureGroupDto.Response getExposure(Long id) {
        ExternalExposureGroup exposure = externalExposureGroupSupport.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid Exposure ID: " + id));
        return ExternalExposureGroupDto.Response.from(exposure);
    }

    @Transactional(readOnly = true)
    public List<ExternalExposureGroupDto.Response> getAllExposures() {
        return externalExposureGroupSupport.findAll().stream()
                .map(ExternalExposureGroupDto.Response::from)
                .collect(Collectors.toList());
    }

    @Transactional
    public Long updateExposure(Long id, ExternalExposureGroupDto.Request request) {
        externalExposureGroupSupport.update(id, request.getMappingId(), request.getDisplayName());
        return id;
    }

    @Transactional
    public void deleteExposure(Long id) {
        externalExposureGroupSupport.delete(id);
    }
}
