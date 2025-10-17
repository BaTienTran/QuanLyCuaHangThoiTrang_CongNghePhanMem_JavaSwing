/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import DTO.VaiTroQuyenDTO;
import config.MySQLConnection;
import java.sql.*;
import java.util.ArrayList;
/**
 *
 * @author PC
 */
public class VaiTroQuyenDAO {
    private Connection connection;
    private PreparedStatement pst;
    
    public ArrayList<VaiTroQuyenDTO> getVaiTroQuyen(int manhomquyen){
        ArrayList<VaiTroQuyenDTO> list = new ArrayList<>();
        try {
            connection = MySQLConnection.getConnection();
            String sql = "select * from vaitroquyen where manhomquyen = ? and trangthai = 1";
            pst = connection.prepareStatement(sql);
            pst.setInt(1, manhomquyen);
            ResultSet rs = pst.executeQuery();
            while(rs.next()){
                VaiTroQuyenDTO vaiTroQuyenDTO = new VaiTroQuyenDTO();
                vaiTroQuyenDTO.setManhomquyen(rs.getInt("manhomquyen"));
                vaiTroQuyenDTO.setMavaitro(rs.getInt("mavaitro"));
                vaiTroQuyenDTO.setKetnoi(rs.getInt("ketnoi"));
                vaiTroQuyenDTO.setThem(rs.getInt("them"));
                vaiTroQuyenDTO.setSua(rs.getInt("sua"));
                vaiTroQuyenDTO.setXoa(rs.getInt("xoa"));
                vaiTroQuyenDTO.setChitiet(rs.getInt("chitiet"));
                list.add(vaiTroQuyenDTO);
            }
        } catch (Exception e) {
            System.out.println(e);
        }
        return list;
    }
    
    public ArrayList<Integer> getVaiTroQuyenbtn(int manhomquyen, int mavaitro){
        ArrayList<Integer> list = new ArrayList<>();
        try {
            connection = MySQLConnection.getConnection();
            String sql = "select * from vaitroquyen where manhomquyen = ? and mavaitro = ? and trangthai = 1";
            pst = connection.prepareStatement(sql);
            pst.setInt(1, manhomquyen);
            pst.setInt(2, mavaitro);
            ResultSet rs = pst.executeQuery();
            while(rs.next()){
                list.add(rs.getInt("them"));
                list.add(rs.getInt("sua"));
                list.add(rs.getInt("xoa"));
                list.add(rs.getInt("chitiet"));
            }
        } catch (Exception e) {
            System.out.println(e);
        }
        return list;
    }
    
    public boolean themVaiTroQuyen(ArrayList<VaiTroQuyenDTO> vaiTroQuyenDTOs){
        boolean result = true;
        try {
            connection = MySQLConnection.getConnection();
            String sql = "insert into vaitroquyen (manhomquyen, mavaitro, ketnoi, them, sua, xoa, chitiet) values(?,?,?,?,?,?,?)";
            pst = connection.prepareStatement(sql);
            for(VaiTroQuyenDTO vaitro : vaiTroQuyenDTOs){
                pst.setInt(1, vaitro.getManhomquyen());
                pst.setInt(2, vaitro.getMavaitro());
                pst.setInt(3, vaitro.getKetnoi());
                pst.setInt(4, vaitro.getThem());
                pst.setInt(5, vaitro.getSua());
                pst.setInt(6, vaitro.getXoa());
                pst.setInt(7, vaitro.getChitiet());
                if(pst.executeUpdate() == 0) result = false;
            }
        } catch (Exception e) {
            System.out.println(e);
            result = false;
        }
        return result;
    }
    
    public boolean suaVaiTroQuyen(ArrayList<VaiTroQuyenDTO> vaiTroQuyenDTOs){
        boolean result = true;
        try {
            connection = MySQLConnection.getConnection();
            String sql = "update vaitroquyen set ketnoi=?, them=?, sua=?, xoa=?, chitiet=? where manhomquyen=? and mavaitro=?";
            pst = connection.prepareStatement(sql);
            for(VaiTroQuyenDTO vaitro : vaiTroQuyenDTOs){
                pst.setInt(1, vaitro.getKetnoi());
                pst.setInt(2, vaitro.getThem());
                pst.setInt(3, vaitro.getSua());
                pst.setInt(4, vaitro.getXoa());
                pst.setInt(5, vaitro.getChitiet());
                pst.setInt(6, vaitro.getManhomquyen());
                pst.setInt(7, vaitro.getMavaitro());
                if(pst.executeUpdate() == 0) result = false;
            }
        } catch (Exception e) {
            System.out.println(e);
            result = false;
        }
        return result;
    }

}
