/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import DTO.GopYDTO;
import config.MySQLConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class GopYDAO {

    Connection connection;
    PreparedStatement pst;

    public GopYDAO() {
    }

    public static GopYDAO getInstance() {
        return new GopYDAO();
    }

    public ArrayList<GopYDTO> getAllGopy() {
        ArrayList<GopYDTO> listGopy = new ArrayList<>();
        connection = MySQLConnection.getConnection();
        String query = "SELECT * FROM gopynoibo";
        try {
            pst = connection.prepareStatement(query);
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                GopYDTO gopYDTO = new GopYDTO();
                gopYDTO.setMaGopY(rs.getInt("magopy"));
                gopYDTO.setNguoigui(rs.getInt("nguoigui"));
                gopYDTO.setTieude(rs.getString("tieude"));
                gopYDTO.setNoidung(rs.getString("noidung"));
                gopYDTO.setNgaygui(rs.getString("ngaygui"));
                gopYDTO.setTrangthai(rs.getInt("trangthai"));
                listGopy.add(gopYDTO);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Không thể tải dữ liệu");
        }
        return listGopy;
    }

    public GopYDTO findGopYByID(int id) {
        GopYDTO gopYDTO = null;
        connection = MySQLConnection.getConnection();
        String query = "SELECT * FROM gopynoibo WHERE magopy = ?";
        try {
            pst = connection.prepareStatement(query);
            pst.setInt(1, id); // Set giá trị id vào câu truy vấn
            ResultSet rs = pst.executeQuery();
            if (rs.next()) { // Kiểm tra nếu có kết quả trả về
                gopYDTO = new GopYDTO();
                gopYDTO.setMaGopY(rs.getInt("magopy"));
                gopYDTO.setNguoigui(rs.getInt("nguoigui"));
                gopYDTO.setTieude(rs.getString("tieude"));
                gopYDTO.setNoidung(rs.getString("noidung"));
                gopYDTO.setNgaygui(rs.getString("ngaygui"));
                gopYDTO.setTrangthai(rs.getInt("trangthai"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Không thể tải dữ liệu");
        }
        return gopYDTO;
    }

    public boolean themGopy(GopYDTO gopYDTO) {
        boolean thanhCong = false;
        String query = "INSERT INTO gopynoibo (nguoigui, tieude, noidung , ngaygui ,trangthai) VALUES (?, ?, ? , ? , ?)";
        try {
            connection = MySQLConnection.getConnection();
            pst = connection.prepareStatement(query);
            pst.setInt(1, gopYDTO.getNguoigui());
            pst.setString(2, gopYDTO.getTieude());
            pst.setString(3, gopYDTO.getNoidung());
            pst.setString(4, gopYDTO.getNgaygui());
            pst.setInt(5, gopYDTO.getTrangthai());
            int rowAff = pst.executeUpdate();
            if (rowAff > 0) {
                thanhCong = true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Lỗi thêm Gop y: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        } finally {
            try {
                if (pst != null) {
                    pst.close();
                }
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
        return thanhCong;
    }

    public String getNameById(int id) {
        String name = null;
        connection = MySQLConnection.getConnection();
        String query = "SELECT nv.hoten FROM gopynoibo gy "
                + "JOIN nhanvien nv ON gy.nguoigui = nv.manv "
                + "WHERE gy.magopy = ?";
        try {
            pst = connection.prepareStatement(query);
            pst.setInt(1, id);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                name = rs.getString("hoten");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Không thể tải dữ liệu");
        }
        return name;
    }

    public boolean updateGopY(GopYDTO gopYDTO) {
        boolean isUpdated = false;
        connection = MySQLConnection.getConnection();
        String query = "UPDATE gopynoibo SET nguoigui = ?, tieude = ?, noidung = ?, ngaygui = ?, trangthai = ? WHERE magopy = ?";

        try {
            pst = connection.prepareStatement(query);

            // Gán giá trị vào các cột cần cập nhật
            pst.setInt(1, gopYDTO.getNguoigui());
            pst.setString(2, gopYDTO.getTieude());
            pst.setString(3, gopYDTO.getNoidung());
            pst.setString(4, gopYDTO.getNgaygui());
            pst.setInt(5, gopYDTO.getTrangthai());
            pst.setInt(6, gopYDTO.getMaGopY()); // Điều kiện cập nhật theo magopy

            // Thực thi câu truy vấn và kiểm tra kết quả
            int rowsAffected = pst.executeUpdate();
            if (rowsAffected > 0) {
                isUpdated = true;
            }

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Không thể cập nhật dữ liệu");
        } finally {
            // Đóng kết nối và các tài nguyên
            try {
                if (pst != null) {
                    pst.close();
                }
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }

        return isUpdated;
    }

}
