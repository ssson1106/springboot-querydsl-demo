package com.example.demo.support;

import com.example.demo.domain.GroupAuthMapping;
import com.example.demo.domain.QGroupAuthMapping;
import com.querydsl.jpa.impl.JPAQueryFactory;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class GroupAuthMappingSupport {

    private final JPAQueryFactory queryFactory;
    private final EntityManager em;

    public GroupAuthMapping save(GroupAuthMapping groupAuthMapping) {
        em.persist(groupAuthMapping);
        return groupAuthMapping;
    }

    public Optional<GroupAuthMapping> findById(Long id) {
        return Optional.ofNullable(
                queryFactory.selectFrom(QGroupAuthMapping.groupAuthMapping)
                        .join(QGroupAuthMapping.groupAuthMapping.groupInfo).fetchJoin()
                        .join(QGroupAuthMapping.groupAuthMapping.authGroup).fetchJoin()
                        .where(QGroupAuthMapping.groupAuthMapping.id.eq(id))
                        .fetchOne()
        );
    }

    public List<GroupAuthMapping> findAll() {
        return queryFactory.selectFrom(QGroupAuthMapping.groupAuthMapping)
                .join(QGroupAuthMapping.groupAuthMapping.groupInfo).fetchJoin()
                .join(QGroupAuthMapping.groupAuthMapping.authGroup).fetchJoin()
                .fetch();
    }

    public long update(Long id, Long groupId, Long authGroupId) {
        // FK updates generally can be tedious in bulk query, but QueryDSL update works for IDs
        long updatedCount = queryFactory.update(QGroupAuthMapping.groupAuthMapping)
                .set(QGroupAuthMapping.groupAuthMapping.groupInfo.id, groupId)
                .set(QGroupAuthMapping.groupAuthMapping.authGroup.id, authGroupId)
                .where(QGroupAuthMapping.groupAuthMapping.id.eq(id))
                .execute();
        em.flush();
        em.clear();
        return updatedCount;
    }

    public long delete(Long id) {
        long deletedCount = queryFactory.delete(QGroupAuthMapping.groupAuthMapping)
                .where(QGroupAuthMapping.groupAuthMapping.id.eq(id))
                .execute();
        em.flush();
        em.clear();
        return deletedCount;
    }
}
