package dao;

import context.DbContext;
import model.TheLoai;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.sql.SQLException;

public class TheLoaiDAO {

    public ArrayList<TheLoai> getAllLoai() throws Exception {
        ArrayList<TheLoai> dsLoai = new ArrayList<>();
        String sql = "SELECT MaLoai, TenLoai FROM TheLoai"; 

        try (Connection con = new DbContext().getConnection();
             PreparedStatement st = con.prepareStatement(sql);
             ResultSet rs = st.executeQuery()) {

            while (rs.next()) {
                dsLoai.add(new TheLoai(rs.getInt("MaLoai"), rs.getString("TenLoai")));
            }
        } catch (SQLException ex) {
            throw new Exception("Lỗi truy vấn TheLoai: " + ex.getMessage());
        }
        return dsLoai;
    }
    
    // Lấy tên loại để hiển thị tiêu đề (CÂU 2)
    public String getTenLoaiByMa(int maLoai) throws Exception {
        String tenLoai = "";
        String sql = "SELECT TenLoai FROM TheLoai WHERE MaLoai = ?";
        
        try (Connection con = new DbContext().getConnection();
             PreparedStatement st = con.prepareStatement(sql)) {
            
            st.setInt(1, maLoai);
            try (ResultSet rs = st.executeQuery()) {
                if (rs.next()) {
                    tenLoai = rs.getString("TenLoai");
                }
            }
        } catch (SQLException ex) {
            throw new Exception("Lỗi truy vấn tên Thể loại: " + ex.getMessage());
        }
        return tenLoai;
    }
}