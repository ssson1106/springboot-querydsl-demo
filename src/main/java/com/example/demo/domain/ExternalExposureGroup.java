package com.example.demo.domain;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(name = "tb_ext_exposure_group")
public class ExternalExposureGroup {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "exposure_id")
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "mapping_id", unique = true)
    private GroupAuthMapping groupAuthMapping;

    @Column(name = "display_name")
    private String displayName;

    @Builder
    public ExternalExposureGroup(GroupAuthMapping groupAuthMapping, String displayName) {
        this.groupAuthMapping = groupAuthMapping;
        this.displayName = displayName;
    }
}
