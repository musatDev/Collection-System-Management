package repository;

import entity.Artist;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import util.HibernateUtil;
import java.util.List;

public class ArtistRepository {

    public void save(Artist artist) {
        Transaction transaction=null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.persist(artist);

            transaction.commit();

        } catch (Exception e) {
            if(transaction!=null){
                transaction.rollback();
            }
            e.printStackTrace();
        }

    }

    public List<Artist> findAll() {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql="SELECT distinct a FROM Artist a LEFT JOIN FETCH a.artifacts";
            Query<Artist> query = session.createQuery(hql,Artist.class);
            return query.list();
        }
    }

    public Artist findById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Artist.class,id);
        }
    }

    public Artist findByIdWithArtifacts(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            String hql = "SELECT a FROM Artist a LEFT JOIN FETCH a.artifacts WHERE a.id = :sanatciId";

            return session.createQuery(hql, Artist.class)
                    .setParameter("sanatciId", id)
                    .uniqueResult();
        }
    }


    public void deleteById(Long id) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            Artist artist = session.get(Artist.class, id);

            if (artist != null) {
                session.remove(artist);
                System.out.println("Sanatçı ve ona bağlı bilgiler silindi.");
            } else {
                System.out.println("Bu ID ile sanatçı bulunamadı.");
            }

            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }
}
