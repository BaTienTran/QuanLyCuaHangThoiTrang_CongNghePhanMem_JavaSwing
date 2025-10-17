/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BUS;

import DAO.SanPhamDAO;
import DTO.SanPhamDTO;
import java.util.ArrayList;

/**
 *
 * @author ADMIN
 */
public class SanPhamBUS {

    SanPhamDAO sanPhamDAO = new SanPhamDAO();

    public SanPhamBUS() {
    }

    public ArrayList<SanPhamDTO> getAllSanPham() {
        return sanPhamDAO.getAllSanPham();
    }
    
    public ArrayList<SanPhamDTO> getAllSanPhamTheoKey(String key) {
        return sanPhamDAO.getAllSanPhamTheoKey(key);
    }

    public boolean themSanPham(SanPhamDTO sanPhamDTO) {
        return sanPhamDAO.themSanPham(sanPhamDTO);
    }

    public boolean xoaSanPham(int maSP) {
    // Lấy thông tin sản phẩm dựa trên mã sản phẩm
    SanPhamDTO sanPham = sanPhamDAO.selectById(maSP);
    if (sanPham != null && sanPham.getSoluongton() == 0) {
        // Nếu số lượng tồn bằng 0, thực hiện xóa sản phẩm
        return sanPhamDAO.xoaSanPham(maSP);
    } else {
        // Nếu số lượng tồn không bằng 0, trả về false hoặc thông báo lỗi
        System.out.println("Không thể xóa sản phẩm vì số lượng tồn không bằng 0.");
        return false;
    }
}


    public boolean suaSanPham(SanPhamDTO sanPhamDTO) {
        return sanPhamDAO.suaSanPham(sanPhamDTO);
    }

    public String selectAnhByMaSP(int masp) {
        return sanPhamDAO.selectHinhAnhByMaSP(masp);
    }

    public SanPhamDTO selectByID(int masp) {
        return sanPhamDAO.selectById(masp);
    }
    private ArrayList<SanPhamDTO> listSP = new ArrayList<>();

    public boolean add(SanPhamDTO lh) {
        boolean check = sanPhamDAO.themSanPham(lh);
        if (check) {

            this.listSP.add(lh);
        }
        return check;
    }

    public boolean checkSize(String tensp, String size) {
        return sanPhamDAO.checkSize(tensp, size);
    }

    public ArrayList<SanPhamDTO> search(String text) {
        text = text.toLowerCase();
        ArrayList<SanPhamDTO> result = new ArrayList<>();
        for (SanPhamDTO i : getAllSanPham()) {
            if (Integer.toString(i.getMasp()).toLowerCase().contains(text) || i.getTensp().toLowerCase().contains(text)) {
                result.add(i);
            }
        }
        return result;
    }
    
}
