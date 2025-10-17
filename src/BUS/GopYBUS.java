/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BUS;

import DAO.GopYDAO;
import DTO.GopYDTO;
import java.util.ArrayList;

/**
 *
 * @author pc
 */
public class GopYBUS {
    GopYDAO gopYDAO = new GopYDAO();

    public GopYBUS() {
    }
    
    public static GopYBUS getInstance(){
        return new GopYBUS();
    }
    
    public String getNameById(int id) {
        return gopYDAO.getNameById(id);
    }
     
    
    public ArrayList<GopYDTO> getAllGopy(){
        return gopYDAO.getAllGopy();
    }
    
    public boolean themGopY(GopYDTO gopYDTO){
        return gopYDAO.themGopy(gopYDTO);
    }
    
    public GopYDTO findGopYByID(int maGopY){
        return gopYDAO.findGopYByID(maGopY);
    }
    
    public boolean updateGopY(GopYDTO gopYDTO){
        return gopYDAO.updateGopY(gopYDTO);
    }
}
