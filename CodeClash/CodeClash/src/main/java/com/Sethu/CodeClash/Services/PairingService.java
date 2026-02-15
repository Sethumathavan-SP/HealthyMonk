package com.Sethu.CodeClash.Services;

import com.Sethu.CodeClash.db.HibernateUtil;
import com.Sethu.CodeClash.db.MatchDAO;
import com.Sethu.CodeClash.db.MatchRequestDAO;
import com.Sethu.CodeClash.models.MatchRequest;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class PairingService {

    public MatchRequest pair(MatchRequest user) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;

        try {
            // Validate user and user.getUser() are not null
            if (user == null || user.getUser() == null) {
                System.err.println("[PAIRING ERROR] Invalid MatchRequest: user or user.getUser() is null");
                return null;
            }

            tx = session.beginTransaction();

            System.out.println(user.toString());
            MatchRequest waitingRequest = MatchRequestDAO.getFirstWaitingRequest(session,user.getUser().getUserName());

            if (waitingRequest != null) {

                System.out.println("[LOCK ACQUIRED] Found waiting request: " + waitingRequest.getPrincipalId());

                MatchDAO.createMatch(user.getPrincipalId(),waitingRequest.getPrincipalId());

                waitingRequest.setStatus("MATCHED");
                MatchRequestDAO.saveOrUpdate(session, waitingRequest);

                user.setStatus("MATCHED");
                user.setCreatedAt(LocalDateTime.now());
                MatchRequestDAO.saveOrUpdate(session, user);

                tx.commit();


                System.out.println("[MATCH SUCCESS] Paired " + user.getPrincipalId() + " with " + waitingRequest.getPrincipalId());
                return waitingRequest;
            } else {

                user.setStatus("WAITING");
                user.setCreatedAt(LocalDateTime.now());
                MatchRequestDAO.saveOrUpdate(session, user);

                tx.commit();

                System.out.println("[ADDED TO QUEUE] User " + user.getPrincipalId() + " is now WAITING");
                return null;
            }
        } catch (Exception e) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
            System.err.println("[PAIRING ERROR] " + e.getMessage());
            e.printStackTrace();
            return null;
        } finally {
            if (session != null && session.isOpen()) {
                session.close();
            }
        }
    }

}
