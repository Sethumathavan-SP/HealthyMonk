package com.Sethu.CodeClash.db;

import com.Sethu.CodeClash.models.TestCase;
import org.hibernate.Session;

import java.util.List;

public class TestCaseDAO {

    public static List<Object[]> fetchInputOutputByQuestionId(int questionId) {
        String hql = "SELECT t.input, t.output FROM TestCase t WHERE t.question.id = :questionId";
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Object[]> results = null;

        try {
            results = session.createQuery(hql, Object[].class)
                    .setParameter("questionId", questionId)
                    .getResultList();
        } finally {
            session.close();
        }

        return results;
    }

}
