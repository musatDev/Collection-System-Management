package repository;

import entity.Appraisal;
import org.hibernate.Session;
import org.hibernate.Transaction;
import util.HibernateUtil;

public class AppraisalRepository {

    public void save(Appraisal appraisal) {
        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.persist(appraisal);

            transaction.commit();

        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
                e.printStackTrace();
            }
        }
    }
}
