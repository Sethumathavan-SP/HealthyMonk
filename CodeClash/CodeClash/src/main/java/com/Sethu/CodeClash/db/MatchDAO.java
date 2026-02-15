package com.Sethu.CodeClash.db;

import com.Sethu.CodeClash.models.Match;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.time.LocalDateTime;

public class MatchDAO {
    public static void createMatch(String player1, String player2) {

        Match match = new Match(player1,player2);
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.merge(match);
        System.out.println(match);
        tx.commit();
    }

    public static Match findActiveMatchByPlayer(String player) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Match m = s.createQuery(
                        "FROM Match m WHERE m.status='ACTIVE' AND (m.player1=:p OR m.player2=:p)",
                        Match.class)
                .setParameter("p", player)
                .setMaxResults(1)
                .uniqueResult();
        s.close();
        return m;
    }

    public static String setWinner(String player) {

        Match match = MatchDAO.findActiveMatchByPlayer(player);
        if (match == null) return null;

        String opponent =
                player.equals(match.getPlayer1()) ?
                        match.getPlayer2() :
                        match.getPlayer1();

        match.setWinner(player);
        match.setStatus("COMPLETED");
        match.setEndedAt(LocalDateTime.now());

        MatchDAO.update(match);

        return opponent;
    }

    public static void update(Match match) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;

        try {
            tx = session.beginTransaction();
            session.merge(match);
            tx.commit();
        } catch(Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        } finally {
            session.close();
        }
    }
}
