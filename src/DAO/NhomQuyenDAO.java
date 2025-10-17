
package DAO;

import DTO.NhomQuyenDTO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import config.MySQLConnection;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class NhomQuyenDAO {
    private Connection connection;
    private PreparedStatement pst;
    
    public NhomQuyenDAO() {
    }

    public ArrayList<NhomQuyenDTO> getAllNhomQuyen() {
        ArrayList<NhomQuyenDTO> listNhomQuyen = new ArrayList<>();
        connection = MySQLConnection.getConnection();
        String query = "SELECT * FROM nhomquyen where trangthai = 1";
        try {
            pst = connection.prepareStatement(query);
            ResultSet resultSet = pst.executeQuery();
            while (resultSet.next()) {
                NhomQuyenDTO nhomQuyenDTO = new NhomQuyenDTO();
                nhomQuyenDTO.setManhomquyen(resultSet.getInt("manhomquyen"));
                nhomQuyenDTO.setTennhomquyen(resultSet.getString("tennhomquyen"));
                listNhomQuyen.add(nhomQuyenDTO);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Không thể tải dữ liệu");
        }
        return listNhomQuyen;
    }
    
    public NhomQuyenDTO selectById(int t) {
        NhomQuyenDTO result = null;
        try {
            connection = (Connection) MySQLConnection.getConnection();
            String sql = "SELECT * FROM nhomquyen WHERE manhomquyen=?";
            pst = (PreparedStatement) connection.prepareStatement(sql);
            pst.setInt(1, t);
            ResultSet rs = (ResultSet) pst.executeQuery();
            while (rs.next()) {
                int manhomquyen = rs.getInt("manhomquyen");
                String tennhomquyen = rs.getString("tennhomquyen");
                result = new NhomQuyenDTO(manhomquyen, tennhomquyen);
            }
            MySQLConnection.closeConnection(connection);
        } catch (Exception e) {
        }
        return result;
    }
    
    public boolean xoaNhomQuyen(int maNhom){
        boolean thanhCong = false;
        try {
            connection = MySQLConnection.getConnection();
            String sql = "update `nhomquyen` set `trangthai` = 0 where manhomquyen = ?";
            pst = connection.prepareStatement(sql);
            pst.setInt(1, maNhom);
            if(pst.executeUpdate() > 0){
                thanhCong = true;
            }
        } catch (Exception e) {
            System.out.println(e);
        }
        return thanhCong;
    }
    
    public boolean themNhomQuyen(NhomQuyenDTO nhomQuyenDTO){
        boolean result = false;
        try {
            connection = MySQLConnection.getConnection();
            String sql = "insert into nhomquyen (tennhomquyen) values(?)";
            pst = connection.prepareStatement(sql);
            pst.setString(1, nhomQuyenDTO.getTennhomquyen());
            if(pst.executeUpdate()>=1) result = true;
        } catch (Exception e) {
            System.out.println(e);
        }
        return result;
    }
    
    public boolean suaNhomQuyen(NhomQuyenDTO nhomQuyenDTO){
        boolean result = false;
        try {
            connection = MySQLConnection.getConnection();
            String sql = "update nhomquyen set tennhomquyen = ? where manhomquyen = ?";
            pst = connection.prepareStatement(sql);
            pst.setString(1, nhomQuyenDTO.getTennhomquyen());
            pst.setInt(2, nhomQuyenDTO.getManhomquyen());
            if(pst.executeUpdate()>=1) result = true;
        } catch (Exception e) {
            System.out.println(e);
        }
        return result;
    }
    
    public int getMaxMaNhomQuyen() {
        int maxMaNhomQuyen = -1;
        try {
            connection = MySQLConnection.getConnection();
            String sql = "SELECT MAX(manhomquyen) AS maxMa FROM nhomquyen";
            pst = connection.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                maxMaNhomQuyen = rs.getInt("maxMa");
            }
        } catch (SQLException e) {
            System.out.println("Lỗi khi lấy mã nhóm quyền lớn nhất: " + e.getMessage());
        }
        return maxMaNhomQuyen;
    }
}
