package controller;

import dao.SanPhamDAO;
import dao.TheLoaiDAO;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "ProductServlet", urlPatterns = {"/san-pham"})
public class ProductServlet extends HttpServlet {
    
    private static final int DEFAULT_MA_LOAI = 1;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        int maLoai = DEFAULT_MA_LOAI;
        String maLoaiParam = request.getParameter("maLoai");
        
        if (maLoaiParam != null && !maLoaiParam.isEmpty()) {
            try {
                maLoai = Integer.parseInt(maLoaiParam);
            } catch (NumberFormatException e) {
                maLoai = DEFAULT_MA_LOAI; 
            }
        }
        
        try {
            TheLoaiDAO loaiDAO = new TheLoaiDAO();
            SanPhamDAO sanPhamDAO = new SanPhamDAO();

            request.setAttribute("dsLoai", loaiDAO.getAllLoai()); 
            
            request.setAttribute("dsSanPham", sanPhamDAO.getSanPhamByMaLoai(maLoai)); 
            
            String tenLoai = loaiDAO.getTenLoaiByMa(maLoai);
            int count = sanPhamDAO.countSanPhamByMaLoai(maLoai);
            
            String tieuDe = String.format("Thể loại %s có %d sản phẩm", tenLoai, count);
            request.setAttribute("TieuDe", tieuDe);
            
            request.getRequestDispatcher("product.jsp").forward(request, response);
            
        } catch (Exception e) {
            request.setAttribute("errorMessage", "Lỗi tải dữ liệu sản phẩm: " + e.getMessage());
            request.getRequestDispatcher("error.jsp").forward(request, response);
        }
    }
}