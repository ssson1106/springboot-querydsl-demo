package com.example.demo.domain;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(name = "tb_group_auth_mapping")
public class GroupAuthMapping {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "mapping_id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "grp_idx")
    private GroupInfo groupInfo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "auth_grp_cd")
    private AuthGroup authGroup;

    @Builder
    public GroupAuthMapping(GroupInfo groupInfo, AuthGroup authGroup) {
        this.groupInfo = groupInfo;
        this.authGroup = authGroup;
    }
}
