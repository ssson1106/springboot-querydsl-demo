package com.example.demo.dto;

import com.example.demo.domain.GroupInfo;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

public class GroupInfoDto {

    @Getter
    @Setter
    public static class Request {
        private String groupName;
    }

    @Getter
    @Builder
    public static class Response {
        private Long id;
        private String groupName;

        public static Response from(GroupInfo entity) {
            return Response.builder()
                    .id(entity.getId())
                    .groupName(entity.getGroupName())
                    .build();
        }
    }
}
