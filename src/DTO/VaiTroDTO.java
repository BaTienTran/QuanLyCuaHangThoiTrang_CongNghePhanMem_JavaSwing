/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DTO;

/**
 *
 * @author PC
 */
public class VaiTroDTO {
    private int mavaitro;
    private String tenvaitro;
    private int trangthai;

    public VaiTroDTO() {
    }

    public VaiTroDTO(int mavaitro, String tenvaitro, int trangthai) {
        this.mavaitro = mavaitro;
        this.tenvaitro = tenvaitro;
        this.trangthai = trangthai;
    }

    public int getMavaitro() {
        return mavaitro;
    }

    public void setMavaitro(int mavaitro) {
        this.mavaitro = mavaitro;
    }

    public String getTenvaitro() {
        return tenvaitro;
    }

    public void setTenvaitro(String tenvaitro) {
        this.tenvaitro = tenvaitro;
    }

    public int getTrangthai() {
        return trangthai;
    }

    public void setTrangthai(int trangthai) {
        this.trangthai = trangthai;
    }
    
    
}
