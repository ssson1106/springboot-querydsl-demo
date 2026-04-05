package com.example.demo.support;

import com.example.demo.domain.AuthGroup;
import com.example.demo.domain.QAuthGroup;
import com.querydsl.jpa.impl.JPAQueryFactory;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class AuthGroupSupport {

    private final JPAQueryFactory queryFactory;
    private final EntityManager em;

    public AuthGroup save(AuthGroup authGroup) {
        em.persist(authGroup);
        return authGroup;
    }

    public Optional<AuthGroup> findById(Long id) {
        return Optional.ofNullable(
                queryFactory.selectFrom(QAuthGroup.authGroup)
                        .where(QAuthGroup.authGroup.id.eq(id))
                        .fetchOne()
        );
    }

    public List<AuthGroup> findAll() {
        return queryFactory.selectFrom(QAuthGroup.authGroup)
                .fetch();
    }

    public long update(Long id, String authName) {
        long updatedCount = queryFactory.update(QAuthGroup.authGroup)
                .set(QAuthGroup.authGroup.authName, authName)
                .where(QAuthGroup.authGroup.id.eq(id))
                .execute();
        em.flush();
        em.clear();
        return updatedCount;
    }

    public long delete(Long id) {
        long deletedCount = queryFactory.delete(QAuthGroup.authGroup)
                .where(QAuthGroup.authGroup.id.eq(id))
                .execute();
        em.flush();
        em.clear();
        return deletedCount;
    }
}
