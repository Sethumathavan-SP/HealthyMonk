package com.Sethu.CodeClash.db;

import com.Sethu.CodeClash.models.MatchRequest;
import jakarta.persistence.LockModeType;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

@Repository
public class MatchRequestDAO {

    public static MatchRequest getFirstWaitingRequest(Session session, String userName) {
        return session.createQuery(
                        "FROM MatchRequest m WHERE m.status = :status AND m.user.userName != :userName ORDER BY m.createdAt ASC", MatchRequest.class)
                .setParameter("status", "WAITING")
                .setParameter("userName", userName)
                .setMaxResults(1)
                .setLockMode(LockModeType.PESSIMISTIC_WRITE)
                .uniqueResult();
    }

    public static void saveOrUpdate(Session session, MatchRequest request) {
        session.merge(request);
    }


}
