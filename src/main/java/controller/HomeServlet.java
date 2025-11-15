package controller;

import dao.SanPhamDAO;
import dao.TheLoaiDAO;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "HomeServlet", urlPatterns = {"/trang-chu"})
public class HomeServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        try {
            TheLoaiDAO loaiDAO = new TheLoaiDAO();
            SanPhamDAO sanPhamDAO = new SanPhamDAO();
            
            request.setAttribute("dsLoai", loaiDAO.getAllLoai()); 
            
            request.setAttribute("dsSanPham", sanPhamDAO.getTop6KhuyenMai()); 
            
            request.getRequestDispatcher("home.jsp").forward(request, response);
            
        } catch (Exception e) {
            request.setAttribute("errorMessage", "Lỗi tải dữ liệu trang chủ: " + e.getMessage());
            request.getRequestDispatcher("error.jsp").forward(request, response);
        }
    }
}