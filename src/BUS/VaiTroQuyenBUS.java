/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BUS;

import DAO.VaiTroQuyenDAO;
import DTO.VaiTroQuyenDTO;
import java.util.ArrayList;

/**
 *
 * @author PC
 */
public class VaiTroQuyenBUS {
    VaiTroQuyenDAO vaiTroQuyenDAO = new VaiTroQuyenDAO();
    
    public ArrayList<VaiTroQuyenDTO> getVaiTroQuyen(int manhomquyen){
        return vaiTroQuyenDAO.getVaiTroQuyen(manhomquyen);
    }
    
    public boolean themVaiTroQuyen(ArrayList<VaiTroQuyenDTO> vaiTroQuyenDTOs){
        return vaiTroQuyenDAO.themVaiTroQuyen(vaiTroQuyenDTOs);
    }
    
    public ArrayList<Integer> getVaiTroQuyenbtn(int manhomquyen, int mavaitro){
        return vaiTroQuyenDAO.getVaiTroQuyenbtn(manhomquyen, mavaitro);
    }
    
    public boolean suaVaiTroQuyen(ArrayList<VaiTroQuyenDTO> vaiTroQuyenDTOs){
        return vaiTroQuyenDAO.suaVaiTroQuyen(vaiTroQuyenDTOs);
    }
}
