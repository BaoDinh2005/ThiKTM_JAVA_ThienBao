package dao;

import context.DbContext;
import model.SanPham;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class SanPhamDAO {
    
    private SanPham readSanPham(ResultSet rs) throws SQLException {
        return new SanPham(
            rs.getInt("MaSP"), 
            rs.getString("TenSP"), 
            rs.getDouble("DonGia"), 
            rs.getString("Hinh"), 
            rs.getInt("MaLoai"), 
            rs.getDate("NgayCapNhat"), 
            rs.getBoolean("KhuyenMai")
        );
    }

    // CÂU 1: Liệt kê 6 sản phẩm khuyến mãi có giá bán giảm dần.
    public ArrayList<SanPham> getTop6KhuyenMai() throws Exception {
        ArrayList<SanPham> ds = new ArrayList<>();
        String sql = "SELECT TOP 6 * FROM SanPham WHERE KhuyenMai = 1 ORDER BY DonGia DESC";

        try (Connection con = new DbContext().getConnection();
             PreparedStatement st = con.prepareStatement(sql);
             ResultSet rs = st.executeQuery()) {

            while (rs.next()) {
                ds.add(readSanPham(rs));
            }
        } catch (SQLException ex) {
            throw new Exception("Lỗi truy vấn TOP 6 Khuyến mãi: " + ex.getMessage());
        }
        return ds;
    }
    
    // CÂU 2: Lấy sản phẩm theo thể loại
    public ArrayList<SanPham> getSanPhamByMaLoai(int maLoai) throws Exception {
        ArrayList<SanPham> ds = new ArrayList<>();
        String sql = "SELECT * FROM SanPham WHERE MaLoai = ?";

        try (Connection con = new DbContext().getConnection();
             PreparedStatement st = con.prepareStatement(sql)) {
            
            st.setInt(1, maLoai);
            try (ResultSet rs = st.executeQuery()) {
                while (rs.next()) {
                    ds.add(readSanPham(rs));
                }
            }
        } catch (SQLException ex) {
            throw new Exception("Lỗi truy vấn Sản phẩm theo Mã loại: " + ex.getMessage());
        }
        return ds;
    }

    // CÂU 2: Thống kê số lượng sản phẩm theo thể loại
    public int countSanPhamByMaLoai(int maLoai) throws Exception {
        String sql = "SELECT COUNT(MaSP) FROM SanPham WHERE MaLoai = ?";
        int count = 0;

        try (Connection con = new DbContext().getConnection();
             PreparedStatement st = con.prepareStatement(sql)) {
            
            st.setInt(1, maLoai);
            try (ResultSet rs = st.executeQuery()) {
                if (rs.next()) {
                    count = rs.getInt(1);
                }
            }
        } catch (SQLException ex) {
            throw new Exception("Lỗi thống kê số lượng Sản phẩm: " + ex.getMessage());
        }
        return count;
    }
}