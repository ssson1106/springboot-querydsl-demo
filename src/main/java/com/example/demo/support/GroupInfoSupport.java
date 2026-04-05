package com.example.demo.support;

import com.example.demo.domain.GroupInfo;
import com.example.demo.domain.QGroupInfo;
import com.querydsl.jpa.impl.JPAQueryFactory;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class GroupInfoSupport {

    private final JPAQueryFactory queryFactory;
    private final EntityManager em;

    public GroupInfo save(GroupInfo groupInfo) {
        em.persist(groupInfo);
        return groupInfo;
    }

    public Optional<GroupInfo> findById(Long id) {
        return Optional.ofNullable(
                queryFactory.selectFrom(QGroupInfo.groupInfo)
                        .where(QGroupInfo.groupInfo.id.eq(id))
                        .fetchOne()
        );
    }

    public List<GroupInfo> findAll() {
        return queryFactory.selectFrom(QGroupInfo.groupInfo)
                .fetch();
    }

    public long update(Long id, String groupName) {
        long updatedCount = queryFactory.update(QGroupInfo.groupInfo)
                .set(QGroupInfo.groupInfo.groupName, groupName)
                .where(QGroupInfo.groupInfo.id.eq(id))
                .execute();
        em.flush();
        em.clear();
        return updatedCount;
    }

    public long delete(Long id) {
        long deletedCount = queryFactory.delete(QGroupInfo.groupInfo)
                .where(QGroupInfo.groupInfo.id.eq(id))
                .execute();
        em.flush();
        em.clear();
        return deletedCount;
    }
}
