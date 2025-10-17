/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DTO;

/**
 *
 * @author pc
 */
public class GopYDTO {

    private int maGopY;
    private String tieude;
    private String noidung;
    private int nguoigui;
    private String ngaygui;
    private int trangthai;

    // Getter và Setter cho maGopY

    public GopYDTO(int maGopY, String tieude, String noidung, int nguoigui, String ngaygui, int trangthai) {
        this.maGopY = maGopY;
        this.tieude = tieude;
        this.noidung = noidung;
        this.nguoigui = nguoigui;
        this.ngaygui = ngaygui;
        this.trangthai = trangthai;
    }

    public GopYDTO() {
    }
    
    
    
    public int getMaGopY() {
        return maGopY;
    }

    public void setMaGopY(int maGopY) {
        this.maGopY = maGopY;
    }

    // Getter và Setter cho tieude
    public String getTieude() {
        return tieude;
    }

    public void setTieude(String tieude) {
        this.tieude = tieude;
    }

    // Getter và Setter cho noidung
    public String getNoidung() {
        return noidung;
    }

    public void setNoidung(String noidung) {
        this.noidung = noidung;
    }

    // Getter và Setter cho nguoigui
    public int getNguoigui() {
        return nguoigui;
    }

    public void setNguoigui(int nguoigui) {
        this.nguoigui = nguoigui;
    }

    // Getter và Setter cho ngaygui
    public String getNgaygui() {
        return ngaygui;
    }

    public void setNgaygui(String ngaygui) {
        this.ngaygui = ngaygui;
    }

    // Getter và Setter cho trangthai
    public int getTrangthai() {
        return trangthai;
    }

    public void setTrangthai(int trangthai) {
        this.trangthai = trangthai;
    }
}

