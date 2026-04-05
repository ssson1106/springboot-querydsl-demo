package com.example.demo.dto;

import com.example.demo.domain.ExternalExposureGroup;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

public class ExternalExposureGroupDto {

    @Getter
    @Setter
    public static class Request {
        private Long mappingId;
        private String displayName;
    }

    @Getter
    @Builder
    public static class Response {
        private Long id;
        private String displayName;
        private Long mappingId;

        public static Response from(ExternalExposureGroup entity) {
            return Response.builder()
                    .id(entity.getId())
                    .displayName(entity.getDisplayName())
                    .mappingId(entity.getGroupAuthMapping() != null ? entity.getGroupAuthMapping().getId() : null)
                    .build();
        }
    }
}
