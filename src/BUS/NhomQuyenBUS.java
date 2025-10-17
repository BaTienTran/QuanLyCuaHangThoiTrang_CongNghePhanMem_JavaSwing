
package BUS;

import DAO.NhomQuyenDAO;
import DTO.NhomQuyenDTO;
import java.util.ArrayList;

public class NhomQuyenBUS {
    private final NhomQuyenDAO nhomQuyenDAO = new NhomQuyenDAO();

    public static NhomQuyenBUS getInstance(){
        return new NhomQuyenBUS();
    }
    
    public ArrayList<NhomQuyenDTO> getAllNhomQuyen() {
        return nhomQuyenDAO.getAllNhomQuyen();
    }
    
    public String[] getArrTenNhomQuyen() {
        int size = getAllNhomQuyen().size();
        String[] result = new String[size];
        for (int i = 0; i < size; i++) {
            result[i] = getAllNhomQuyen().get(i).getTennhomquyen();
        }
        return result;
    }
    
    public NhomQuyenDTO selectByID(int manhomquyen){
        return nhomQuyenDAO.selectById(manhomquyen);
    }
    
    public boolean xoaNhomQuyen(int manhomquyen){
        return nhomQuyenDAO.xoaNhomQuyen(manhomquyen);
    }
    
    public boolean themNhomQuyen(NhomQuyenDTO nhomQuyenDTO){
        return nhomQuyenDAO.themNhomQuyen(nhomQuyenDTO);
    }
    
    public boolean suaNhomQuyen(NhomQuyenDTO nhomQuyenDTO){
        return nhomQuyenDAO.suaNhomQuyen(nhomQuyenDTO);
    }
    
    public int getMaxMaNhomQuyen(){
        return nhomQuyenDAO.getMaxMaNhomQuyen();
    }
}
