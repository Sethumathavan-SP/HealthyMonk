package com.Sethu.CodeClash.db;

import com.Sethu.CodeClash.models.Leaderboard;
import com.Sethu.CodeClash.models.User;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class UserDAO {

    public boolean createUser(String email, String userName, String passwordHash) {
        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.persist(new User(email, userName, passwordHash,0));
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            return false;
        }
    }

    public boolean isUserPresent(String email) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.find(User.class, email) != null;
        }
    }

    public String getPasswordHash(String email) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "SELECT u.passwordHash FROM User u WHERE u.email = :email";
            return session.createQuery(hql, String.class)
                    .setParameter("email", email)
                    .uniqueResult();
        }
    }

    public User getUser(String userName) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "FROM User u WHERE u.userName = :userName";
            return session.createQuery(hql, User.class)
                    .setParameter("userName", userName)
                    .uniqueResult();
        }
    }

    public void updateRatings(User winner, User loser) {
        int K = 32;

        double expectedWinner = 1 / (1 + Math.pow(10, (loser.getRating() - winner.getRating()) / 400.0));
        double expectedLoser  = 1 / (1 + Math.pow(10, (winner.getRating() - loser.getRating()) / 400.0));

        int newWinnerRating = (int) Math.round(winner.getRating() + K * (1 - expectedWinner));
        int newLoserRating  = (int) Math.round(loser.getRating()  + K * (0 - expectedLoser));

        winner.setRating(newWinnerRating);
        loser.setRating(newLoserRating);


        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();

            session.merge(winner);
            session.merge(loser);

            tx.commit();
        }
    }


    public List<Leaderboard> getLeaderBoard() {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            List<User> users = session
                    .createQuery("FROM User u ORDER BY u.rating DESC", User.class)
                    .setMaxResults(10)
                    .list();

            List<Leaderboard> lb = new ArrayList<>();

            for (int i = 0; i < users.size(); i++) {
                User u = users.get(i);
                lb.add(new Leaderboard(i + 1, u.getUserName(), u.getRating()));
            }

            return lb;
        }
    }

}
