package com.example.demo.dto;

import com.example.demo.domain.GroupAuthMapping;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

public class GroupAuthMappingDto {

    @Getter
    @Setter
    public static class Request {
        private Long groupId;
        private Long authGroupId;
    }

    @Getter
    @Builder
    public static class Response {
        private Long id;
        private String groupName;
        private String authName;

        public static Response from(GroupAuthMapping entity) {
            return Response.builder()
                    .id(entity.getId())
                    .groupName(entity.getGroupInfo() != null ? entity.getGroupInfo().getGroupName() : null)
                    .authName(entity.getAuthGroup() != null ? entity.getAuthGroup().getAuthName() : null)
                    .build();
        }
    }
}
