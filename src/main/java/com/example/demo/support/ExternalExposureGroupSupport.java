package com.example.demo.support;

import com.example.demo.domain.ExternalExposureGroup;
import com.example.demo.domain.QExternalExposureGroup;
import com.querydsl.jpa.impl.JPAQueryFactory;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class ExternalExposureGroupSupport {

    private final JPAQueryFactory queryFactory;
    private final EntityManager em;

    public ExternalExposureGroup save(ExternalExposureGroup externalExposureGroup) {
        em.persist(externalExposureGroup);
        return externalExposureGroup;
    }

    public Optional<ExternalExposureGroup> findById(Long id) {
        return Optional.ofNullable(
                queryFactory.selectFrom(QExternalExposureGroup.externalExposureGroup)
                        .join(QExternalExposureGroup.externalExposureGroup.groupAuthMapping).fetchJoin()
                        .where(QExternalExposureGroup.externalExposureGroup.id.eq(id))
                        .fetchOne()
        );
    }

    public List<ExternalExposureGroup> findAll() {
        return queryFactory.selectFrom(QExternalExposureGroup.externalExposureGroup)
                .join(QExternalExposureGroup.externalExposureGroup.groupAuthMapping).fetchJoin()
                .fetch();
    }

    public long update(Long id, Long mappingId, String displayName) {
        long updatedCount = queryFactory.update(QExternalExposureGroup.externalExposureGroup)
                .set(QExternalExposureGroup.externalExposureGroup.groupAuthMapping.id, mappingId)
                .set(QExternalExposureGroup.externalExposureGroup.displayName, displayName)
                .where(QExternalExposureGroup.externalExposureGroup.id.eq(id))
                .execute();
        em.flush();
        em.clear();
        return updatedCount;
    }

    public long delete(Long id) {
        long deletedCount = queryFactory.delete(QExternalExposureGroup.externalExposureGroup)
                .where(QExternalExposureGroup.externalExposureGroup.id.eq(id))
                .execute();
        em.flush();
        em.clear();
        return deletedCount;
    }
}
