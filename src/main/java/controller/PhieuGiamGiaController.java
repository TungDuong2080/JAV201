package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.LoaiPhieuGiamGia;
import model.PhieuGiamGia;
import repository.RepoLoai;
import repository.RepoPhieu;

import java.io.IOException;

@WebServlet(name = "PhieuGiamGiaController", value = {"/phieuGiamGia/hien-thi",
"/phieuGiamGia/remove",
"/phieuGiamGia/add",
"/phieuGiamGia/search"})
public class PhieuGiamGiaController extends HttpServlet {

    private final RepoLoai repoLoai = new RepoLoai();
    private final RepoPhieu repoPhieu = new RepoPhieu();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String uri = req.getRequestURI();
        if (uri.contains("hien-thi")) {
            hienThi(req,resp);
        }else if(uri.contains("remove")){
            xoa(req,resp);
        }else if(uri.contains("search")){
            timKiem(req,resp);
        }
    }

    private void timKiem(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
        String ten = req.getParameter("ten");
        req.setAttribute("listPhieuGiamGia", repoPhieu.timKiem(ten));
        req.setAttribute("listLoaiPGG", repoLoai.getAll());
        req.getRequestDispatcher("/pgg/hien-thi.jsp").forward(req,resp);
    }

    private void xoa(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Integer id = Integer.parseInt(req.getParameter("id"));
        repoPhieu.xoa(id);
        resp.sendRedirect(req.getContextPath() + "/phieuGiamGia/hien-thi");
    }

    private void hienThi(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setAttribute("listPhieuGiamGia",repoPhieu.getAll());
        req.setAttribute("listLoaiPGG",repoLoai.getAll());
        req.getRequestDispatcher("/pgg/hien-thi.jsp").forward(req,resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Integer ID = Integer.valueOf(req.getParameter("id"));
        String ma = req.getParameter("ma");
        String ten = req.getParameter("ten");
        Integer soLuong = Integer.valueOf(req.getParameter("soLuong"));

        Integer loaiPhieuId = Integer.valueOf(req.getParameter("loaiPhieuId"));
        LoaiPhieuGiamGia lpg = repoLoai.findById(loaiPhieuId);

        PhieuGiamGia pgg = new PhieuGiamGia();
        pgg.setId(ID);
        pgg.setMa(ma);
        pgg.setTen(ten);
        pgg.setSoLuong(soLuong);
        pgg.setLoaiPhieuGiamGia(lpg);

        repoPhieu.them(pgg);

        resp.sendRedirect(req.getContextPath() + "/phieuGiamGia/hien-thi");
    }
}
