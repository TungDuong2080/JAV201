package repository;

import model.LoaiPhieuGiamGia;
import org.hibernate.Session;
import util.HibernateConfig;

import java.util.List;

public class RepoLoai {

    private Session session = null;

    public RepoLoai() {
        session = HibernateConfig.getFACTORY().openSession();
    }

    public List<LoaiPhieuGiamGia> getAll() {
        return session.createQuery("select lpgg from LoaiPhieuGiamGia lpgg").list();
    }

    public LoaiPhieuGiamGia findById(Integer id) {
        return session.get(LoaiPhieuGiamGia.class, id);
    }
}
