package com.Sethu.CodeClash.db;

import com.Sethu.CodeClash.models.Questions;
import com.Sethu.CodeClash.models.TestCase;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

public class QuestionsDAO {

    public static void saveQuestion(Questions question) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.persist(question);

        tx.commit();
        session.close();
    }

    public static Questions getRandomQuestion() {
        Session session = HibernateUtil.getSessionFactory().openSession();

        String hql = "FROM Questions q ORDER BY function('RANDOM')";
        Query<Questions> query = session.createQuery(hql, Questions.class);
        query.setMaxResults(1);

        return query.uniqueResult();
    }

}
