package repository;

import jakarta.persistence.Query;
import model.PhieuGiamGia;
import org.hibernate.Session;
import util.HibernateConfig;

import java.util.List;

public class RepoPhieu {

    private Session session = null;

    public RepoPhieu() {
        session = HibernateConfig.getFACTORY().openSession();
    }

    public List<PhieuGiamGia> getAll() {
        return session.createQuery("select pgg from PhieuGiamGia pgg").list();
    }

    public PhieuGiamGia getById(Integer id) {
        return session.get(PhieuGiamGia.class, id);
    }

    public void them(PhieuGiamGia pgg) {
        try {
            session.getTransaction().begin();
            session.save(pgg);
            session.getTransaction().commit();
        } catch (Exception e) {
            session.getTransaction().rollback();
            e.printStackTrace();
        }
    }

    public void xoa(Integer id) {
        try {
            session.getTransaction().begin();
            session.delete(this.getById(id));
            session.getTransaction().commit();
        } catch (Exception e) {
            session.getTransaction().rollback();
            e.printStackTrace();
        }
    }

    public List<PhieuGiamGia> timKiem(String ten) {
        Query query = session.createQuery("select pgg from PhieuGiamGia pgg where pgg.ten like :ten");
        query.setParameter("ten", "%"+ten+"%");
        return query.getResultList();
    }
}
