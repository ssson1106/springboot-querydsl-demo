package com.example.demo.service;

import com.example.demo.domain.AuthGroup;
import com.example.demo.dto.AuthGroupDto;
import com.example.demo.support.AuthGroupSupport;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AuthGroupService {

    private final AuthGroupSupport authGroupSupport;

    @Transactional
    public AuthGroupDto.Response createAuthGroup(AuthGroupDto.Request request) {
        AuthGroup newAuth = AuthGroup.builder()
                .authName(request.getAuthName())
                .build();
        AuthGroup saved = authGroupSupport.save(newAuth);
        return AuthGroupDto.Response.from(saved);
    }

    @Transactional(readOnly = true)
    public AuthGroupDto.Response getAuthGroup(Long id) {
        AuthGroup authGroup = authGroupSupport.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid AuthGroup ID: " + id));
        return AuthGroupDto.Response.from(authGroup);
    }

    @Transactional(readOnly = true)
    public List<AuthGroupDto.Response> getAllAuthGroups() {
        return authGroupSupport.findAll().stream()
                .map(AuthGroupDto.Response::from)
                .collect(Collectors.toList());
    }

    @Transactional
    public Long updateAuthGroup(Long id, AuthGroupDto.Request request) {
        authGroupSupport.update(id, request.getAuthName());
        return id;
    }

    @Transactional
    public void deleteAuthGroup(Long id) {
        authGroupSupport.delete(id);
    }
}
