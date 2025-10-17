/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DTO;

/**
 *
 * @author PC
 */
public class VaiTroQuyenDTO {
    private int manhomquyen;
    private int mavaitro;
    private int ketnoi;
    private int them;
    private int sua;
    private int xoa;
    private int chitiet;
    private int trangthai;

    public VaiTroQuyenDTO() {
    }


    public VaiTroQuyenDTO(int manhomquyen, int mavaitro, int ketnoi, int them, int sua, int xoa, int chitiet) {
        this.manhomquyen = manhomquyen;
        this.mavaitro = mavaitro;
        this.ketnoi = ketnoi;
        this.them = them;
        this.sua = sua;
        this.xoa = xoa;
        this.chitiet = chitiet;
    }

    public int getManhomquyen() {
        return manhomquyen;
    }

    public void setManhomquyen(int manhomquyen) {
        this.manhomquyen = manhomquyen;
    }

    public int getMavaitro() {
        return mavaitro;
    }

    public void setMavaitro(int mavaitro) {
        this.mavaitro = mavaitro;
    }

    public int getKetnoi() {
        return ketnoi;
    }

    public void setKetnoi(int ketnoi) {
        this.ketnoi = ketnoi;
    }

    public int getThem() {
        return them;
    }

    public void setThem(int them) {
        this.them = them;
    }

    public int getSua() {
        return sua;
    }

    public void setSua(int sua) {
        this.sua = sua;
    }

    public int getXoa() {
        return xoa;
    }

    public void setXoa(int xoa) {
        this.xoa = xoa;
    }

    public int getChitiet() {
        return chitiet;
    }

    public void setChitiet(int chitiet) {
        this.chitiet = chitiet;
    }

    public int getTrangthai() {
        return trangthai;
    }

    public void setTrangthai(int trangthai) {
        this.trangthai = trangthai;
    }  
}
