package repository;

import entity.Artifact;
import org.hibernate.Session;
import org.hibernate.Transaction;
import util.HibernateUtil;

public class ArtifactRepository {

    public void save(Artifact artifact) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.save(artifact);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
                e.printStackTrace();
            }
        }
    }

    public java.util.List<Artifact> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            return session.createQuery("FROM Artifact",Artifact.class).list();
        }
    }

    public Artifact findById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Artifact.class, id);
        }
    }

    public void deleteById(Long id) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            Artifact artifact = session.get(Artifact.class, id);

            if (artifact != null) {
                session.remove(artifact);
                System.out.println("Eser ve esere ait tüm bilgiler silindi.");
            } else {
                System.out.println("Bu ID ile eser bulunamadı.");
            }

            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

}
