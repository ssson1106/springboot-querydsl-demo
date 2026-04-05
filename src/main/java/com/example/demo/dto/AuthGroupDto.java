package com.example.demo.dto;

import com.example.demo.domain.AuthGroup;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

public class AuthGroupDto {

    @Getter
    @Setter
    public static class Request {
        private String authName;
    }

    @Getter
    @Builder
    public static class Response {
        private Long id;
        private String authName;

        public static Response from(AuthGroup entity) {
            return Response.builder()
                    .id(entity.getId())
                    .authName(entity.getAuthName())
                    .build();
        }
    }
}
