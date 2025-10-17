package DAO;

import DTO.ChiTietPhieuNhapDTO;
import DTO.ChiTietPhieuXuatDTO;
import DTO.PhieuNhapDTO;
import DTO.PhieuXuatDTO;
import config.MySQLConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.time.LocalDateTime;
import java.sql.Timestamp;
import java.util.logging.Level;

public class PhieuXuatDAO {

    private Connection connection;
    private PreparedStatement ps;

    public static PhieuXuatDAO getInstance() {
        return new PhieuXuatDAO();
    }

    public PhieuXuatDAO() {
        connection = MySQLConnection.getConnection();
    }

    // Phương thức để lấy thời gian hiện tại
    private LocalDateTime getCurrentDateTime() {
        return LocalDateTime.now();
    }

    public void insertPhieuXuat(PhieuXuatDTO phieuXuatDTO, long now) {
        try {
            Timestamp currentTime = new Timestamp(now); // Tạo đối tượng Timestamp từ giá trị now
            // Chèn dữ liệu vào cơ sở dữ liệu
            String sql = "INSERT INTO phieuxuat (maphieuxuat, thoigian, makh, manv, tongtien, trangthai) VALUES (?, ?, ?, ?, ?, 1)";

            ps = connection.prepareStatement(sql);
            ps.setInt(1, phieuXuatDTO.getMaphieuxuat());
            ps.setTimestamp(2, currentTime); // Sử dụng currentTime thay vì Timestamp.valueOf(currentTime)
            ps.setInt(3, phieuXuatDTO.getMakh());
            ps.setInt(4, phieuXuatDTO.getManv());
            ps.setLong(5, phieuXuatDTO.getTongTien());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            // Xử lý hoặc thông báo lỗi theo nhu cầu của bạn
        } finally {
            try {
                if (ps != null) {
                    ps.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    public ArrayList<PhieuXuatDTO> getAllPhieuXuat() {
        ArrayList<PhieuXuatDTO> listPhieuXuat = new ArrayList<>();
        String sql = "SELECT * FROM phieuxuat WHERE trangthai = 1 ORDER BY maphieuxuat DESC";
        try {
            ps = connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                PhieuXuatDTO phieuXuatDTO = new PhieuXuatDTO();
                phieuXuatDTO.setMaphieuxuat(rs.getInt("maphieuxuat"));
                // Lấy thời gian từ ResultSet dưới dạng long
                long timeInMillis = rs.getTimestamp("thoigian").getTime();
                // Tạo đối tượng java.sql.Timestamp từ thời gian dưới dạng long
                Timestamp time = new Timestamp(timeInMillis);
                phieuXuatDTO.setThoigiantao(time);

                phieuXuatDTO.setMakh(rs.getInt("makh"));
                phieuXuatDTO.setManv(rs.getInt("manv"));
                phieuXuatDTO.setTongTien(rs.getLong("tongtien"));
                listPhieuXuat.add(phieuXuatDTO);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            // Xử lý hoặc thông báo lỗi theo nhu cầu của bạn
        } finally {
            try {
                if (ps != null) {
                    ps.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return listPhieuXuat;
    }

    public PhieuXuatDTO selectById(int mapx) {
        PhieuXuatDTO result = null;
        try {
            connection = MySQLConnection.getConnection();
            String sql = "SELECT * FROM phieuxuat WHERE maphieuxuat=?";
            ps = connection.prepareStatement(sql);
            ps.setInt(1, mapx);
            ResultSet rs = (ResultSet) ps.executeQuery();
            while (rs.next()) {
                int maphieuxuat = rs.getInt("maphieuxuat");
                long timeInMillis = rs.getTimestamp("thoigian").getTime();
                Timestamp time = new Timestamp(timeInMillis);
                int makh = rs.getInt("makh");
                int manv = rs.getInt("manv");
                long tongtien = rs.getLong("tongtien");
                int trangthai = rs.getInt("trangthai");
                result = new PhieuXuatDTO(maphieuxuat, time, tongtien, manv, makh, trangthai);
            }
            MySQLConnection.closeConnection(connection);
        } catch (SQLException e) {
        }
        return result;
    }

    //Lẫy mã phiếu nhập
    public int getLatestMaPhieuXuat() {
        // Truy vấn cơ sở dữ liệu để lấy mã phiếu nhập lớn nhất đã được tạo
        String sql = "SELECT MAX(maphieuxuat) FROM phieuxuat";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException ex) {
        }
        return 0;
    }

    public boolean DeletePhieuXuat(int mapx) {
        boolean thanhCong = false;
        PreparedStatement psDeletePhieuXuat = null;
        PreparedStatement psDeleteChiTietPhieuXuat = null;

        try {
            connection = MySQLConnection.getConnection();

            // Lấy danh sách các sản phẩm trong phiếu nhập
            ArrayList<ChiTietPhieuXuatDTO> listPn = ChiTietPhieuXuatDAO.getInstance().selectAll(Integer.toString(mapx));

            // Xóa chi tiết phiếu xuất
            String sqlDeleteChiTietPhieuXuat = "DELETE FROM ctphieuxuat WHERE maphieuxuat = ?";
            psDeleteChiTietPhieuXuat = connection.prepareStatement(sqlDeleteChiTietPhieuXuat);
            psDeleteChiTietPhieuXuat.setInt(1, mapx);
            int rowsDeletedChiTiet = psDeleteChiTietPhieuXuat.executeUpdate();

            // Xóa phiếu xuất
            String sqlDeletePhieuXuat = "DELETE FROM phieuxuat WHERE maphieuxuat = ?";
            psDeletePhieuXuat = connection.prepareStatement(sqlDeletePhieuXuat);
            psDeletePhieuXuat.setInt(1, mapx);
            int rowsDeletedPhieuXuat = psDeletePhieuXuat.executeUpdate();

            if (rowsDeletedPhieuXuat > 0 && rowsDeletedChiTiet > 0) {

                for (ChiTietPhieuXuatDTO chiTiet : listPn) {
                    ChiTietPhieuXuatDAO.getInstance().updateSoluongton(chiTiet.getMasp(), -chiTiet.getSoluong());
                }
                thanhCong = true;
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return thanhCong;
    }

    public ArrayList<PhieuXuatDTO> findAllPhieuXuat(String kh, String nv, String ngayBD, String ngayKT, Long[] arr) {
        ArrayList<PhieuXuatDTO> phieuXuatList = new ArrayList<>();
        StringBuilder sql = new StringBuilder("SELECT px.* FROM phieuxuat px ");
        appendJoin(sql, kh, nv);
        buildWhereClause(sql, kh, nv, ngayBD, ngayKT, arr);
        sql.append(" ORDER BY px.maphieuxuat DESC");

        try (Connection conn = MySQLConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql.toString())) {
            setPreparedStatementParameters(stmt, kh, nv, ngayBD, ngayKT, arr);
            ResultSet rs = stmt.executeQuery();
            phieuXuatList = processResultSet(rs);
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return phieuXuatList;
    }

    private void buildWhereClause(StringBuilder sql, String kh, String nv, String ngayBD, String ngayKT, Long[] arr) {
        sql.append(" WHERE 1=1");

        if (kh != null && !kh.trim().isEmpty() && !kh.equalsIgnoreCase("Tất cả")) {
            sql.append(" AND kh.tenkhachhang LIKE ?");
        }
        if (nv != null && !nv.trim().isEmpty() && !nv.equalsIgnoreCase("Tất cả")) {
            sql.append(" AND nv.hoten LIKE ?");
        }
        if (ngayBD != null && !ngayBD.trim().isEmpty()) {
            sql.append(" AND DATE(px.thoigian) >= ?");
        }
        if (ngayKT != null && !ngayKT.trim().isEmpty()) {
            sql.append(" AND DATE(px.thoigian) <= ?");
        }
        if (arr != null && arr[0] != null && arr[0] > 0) {
            sql.append(" AND px.tongtien >= ?");
        }
        if (arr != null && arr[1] != null && arr[1] > 0) {
            sql.append(" AND px.tongtien <= ?");
        }
    }

    private void setPreparedStatementParameters(PreparedStatement stmt, String kh, String nv, String ngayBD, String ngayKT, Long[] arr) throws SQLException {
        int paramIndex = 1;

        if (kh != null && !kh.trim().isEmpty() && !kh.equalsIgnoreCase("Tất cả")) {
            stmt.setString(paramIndex++, "%" + kh + "%");
        }
        if (nv != null && !nv.trim().isEmpty() && !nv.equalsIgnoreCase("Tất cả")) {
            stmt.setString(paramIndex++, "%" + nv + "%");
        }
        if (ngayBD != null && !ngayBD.trim().isEmpty()) {
            stmt.setString(paramIndex++, ngayBD);
        }
        if (ngayKT != null && !ngayKT.trim().isEmpty()) {
            stmt.setString(paramIndex++, ngayKT);
        }
        if (arr != null && arr[0] != null && arr[0] > 0) {
            stmt.setLong(paramIndex++, arr[0]);
        }
        if (arr != null && arr[1] != null && arr[1] > 0) {
            stmt.setLong(paramIndex++, arr[1]);
        }
    }

    private ArrayList<PhieuXuatDTO> processResultSet(ResultSet rs) throws SQLException {
        ArrayList<PhieuXuatDTO> phieuXuatList = new ArrayList<>();

        while (rs.next()) {
            PhieuXuatDTO phieuXuat = new PhieuXuatDTO();
            phieuXuat.setMaphieuxuat(rs.getInt("maphieuxuat"));
            phieuXuat.setManv(rs.getInt("manv"));
            phieuXuat.setMakh(rs.getInt("makh"));
            phieuXuat.setThoigiantao(rs.getTimestamp("thoigian"));
            phieuXuat.setTongTien(rs.getLong("tongtien"));
            phieuXuatList.add(phieuXuat);
        }

        return phieuXuatList;
    }

    private void appendJoin(StringBuilder sql, String kh, String nv) {
        if (kh != null && !kh.trim().isEmpty() && !kh.equalsIgnoreCase("Tất cả")) {
            sql.append(" JOIN khachhang kh ON px.makh = kh.makh");
        }
        if (nv != null && !nv.trim().isEmpty() && !nv.equalsIgnoreCase("Tất cả")) {
            sql.append(" JOIN nhanvien nv ON px.manv = nv.manv");
        }
    }
}