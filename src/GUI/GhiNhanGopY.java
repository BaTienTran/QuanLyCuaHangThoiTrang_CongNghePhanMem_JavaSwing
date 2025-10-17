package GUI;

import BUS.GopYBUS;
import BUS.NhanVienBUS;
import DAO.GopYDAO;
import DTO.GopYDTO;
import GUI.GY.ChiTietGopY;
import GUI.NVien.ChiTietNhanVien;
import javax.swing.*;
import com.formdev.flatlaf.extras.FlatSVGIcon;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

public class GhiNhanGopY extends javax.swing.JPanel implements ActionListener {

    
    DefaultTableModel tblModel;
    GopYBUS gopYBUS = new GopYBUS();
    GopYDAO gopYDAO = new GopYDAO();
    NhanVienBUS nhanVienBUS = new NhanVienBUS();
    ChiTietGopY chiTietGopY;
    ArrayList<GopYDTO> listGhiNhanGopY = gopYBUS.getAllGopy(); 

    public GhiNhanGopY(ArrayList<Integer> arr) {
        initComponents();
        if(arr.get(1) == 0) btnChiTietGY.setEnabled(false);
        addIcon();
        Color BackgroundColor = new Color(240, 247, 250);
        this.setOpaque(false);
        this.setBorder(new EmptyBorder(10, 10, 10, 10));
        setPreferredSize(new Dimension(1200, 800));

        pnlCenter.setBorder(new EmptyBorder(20, 0, 0, 0));

        pnlCenter.setBackground(BackgroundColor);
        tblGopY.setFocusable(false);
        tblGopY.setDefaultEditor(Object.class, null); // set ko cho sửa dữ liệu trên table
        tblGopY.getColumnModel().getColumn(1).setPreferredWidth(180);
        tblGopY.setFocusable(false);
        tblGopY.setAutoCreateRowSorter(true);

        btnChiTietGY.addActionListener(this);

        setLayout(new BorderLayout());
        setPreferredSize(new Dimension(1200, 800));
        this.add(pnlTop, BorderLayout.NORTH);
        this.add(pnlCenter, BorderLayout.CENTER);
        hienThiListGhiNhanGopY(listGhiNhanGopY);
    }

    public GhiNhanGopY(){
        initComponents();
        addIcon();
        Color BackgroundColor = new Color(240, 247, 250);
        this.setOpaque(false);
        this.setBorder(new EmptyBorder(10, 10, 10, 10));
        setPreferredSize(new Dimension(1200, 800));

        pnlCenter.setBorder(new EmptyBorder(20, 0, 0, 0));

        pnlCenter.setBackground(BackgroundColor);
        tblGopY.setFocusable(false);
        tblGopY.setDefaultEditor(Object.class, null); // set ko cho sửa dữ liệu trên table
        tblGopY.getColumnModel().getColumn(1).setPreferredWidth(180);
        tblGopY.setFocusable(false);
        tblGopY.setAutoCreateRowSorter(true);

        btnChiTietGY.addActionListener(this);

        setLayout(new BorderLayout());
        setPreferredSize(new Dimension(1200, 800));
        this.add(pnlTop, BorderLayout.NORTH);
        this.add(pnlCenter, BorderLayout.CENTER);
        hienThiListGhiNhanGopY(listGhiNhanGopY);
    }

    private void addIcon() {
        btnChiTietGY.setIcon(new FlatSVGIcon("./icon/detail.svg"));
    }
    
    public void hienThiListGhiNhanGopY(ArrayList<GopYDTO> listGhiNhanGopY) {
        gopYBUS = new GopYBUS();
        gopYDAO = new GopYDAO();
        DefaultTableModel model = (DefaultTableModel) tblGopY.getModel();
        model.setRowCount(0);
        for (GopYDTO GopY : listGhiNhanGopY) {
            Object[] row = {
                GopY.getMaGopY(),    
                GopY.getTieude(),
                GopY.getNoidung(),
                nhanVienBUS.selectByID(GopY.getNguoigui()).getHoten(),
                GopY.getNgaygui(),
                GopY.getTrangthai() == 1 ? "Chưa xem" : "Đã xem",
            };
            model.addRow(row);
        }
        // Tạo renderer để hiển thị nội dung ở giữa ô
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);

        // Áp dụng renderer cho từng cột trong bảng
        for (int i = 0; i < tblGopY.getColumnCount(); i++) {
            tblGopY.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }
    }

    public void hienThiListGhiNhanGopY() {
        gopYBUS = new GopYBUS();
        gopYDAO = new GopYDAO();
        listGhiNhanGopY = gopYBUS.getAllGopy();
        DefaultTableModel model = (DefaultTableModel) tblGopY.getModel();
        model.setRowCount(0);
        for (GopYDTO GopY : listGhiNhanGopY) {
            Object[] row = {
                GopY.getMaGopY(),    
                GopY.getTieude(),
                GopY.getNoidung(),
                GopY.getNguoigui(),
                GopY.getNgaygui(),
                GopY.getTrangthai() == 1 ? "Chưa xem" : "Đã xem",
            };
            model.addRow(row);
        }

        // Tạo renderer để hiển thị nội dung ở giữa ô
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);

        // Áp dụng renderer cho từng cột trong bảng
        for (int i = 0; i < tblGopY.getColumnCount(); i++) {
            tblGopY.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }
    }
    
    public void lamMoiDuLieu(){
        listGhiNhanGopY = gopYBUS.getAllGopy();
        hienThiListGhiNhanGopY(listGhiNhanGopY);
    }


    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlTop = new javax.swing.JPanel();
        btnChiTietGY = new javax.swing.JButton();
        pnlCenter = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblGopY = new javax.swing.JTable();

        setPreferredSize(new java.awt.Dimension(1200, 800));
        setLayout(new java.awt.BorderLayout());

        pnlTop.setBackground(new java.awt.Color(255, 255, 255));
        pnlTop.setPreferredSize(new java.awt.Dimension(1200, 70));

        btnChiTietGY.setText("Chi tiết");
        btnChiTietGY.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnChiTietGYActionPerformed(evt);
            }
        });
        pnlTop.add(btnChiTietGY);

        add(pnlTop, java.awt.BorderLayout.NORTH);

        tblGopY.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "Mã góp ý", "Tiêu đề", "Nội dung", "Người gửi", "Ngày gửi", "Trạng thái"
            }
        ));
        jScrollPane1.setViewportView(tblGopY);

        javax.swing.GroupLayout pnlCenterLayout = new javax.swing.GroupLayout(pnlCenter);
        pnlCenter.setLayout(pnlCenterLayout);
        pnlCenterLayout.setHorizontalGroup(
            pnlCenterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 853, Short.MAX_VALUE)
        );
        pnlCenterLayout.setVerticalGroup(
            pnlCenterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 230, Short.MAX_VALUE)
        );

        add(pnlCenter, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void btnChiTietGYActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnChiTietGYActionPerformed
        
    }//GEN-LAST:event_btnChiTietGYActionPerformed
    
    
       
    private GopYDTO selectGopY() {
        int selectedRow = tblGopY.getSelectedRow();
        GopYDTO result = null;
        if (selectedRow != -1) {
            int magy = (int) tblGopY.getValueAt(selectedRow, 0);
            gopYBUS = new GopYBUS();
            result = gopYBUS.findGopYByID(magy);
        }
        return result;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnChiTietGY) {
            if (selectGopY() != null) {
                chiTietGopY = new ChiTietGopY(selectGopY(), this);
                chiTietGopY.setLocationRelativeTo(null);
                chiTietGopY.setVisible(true);
            } else {
                JOptionPane.showMessageDialog(null, "Vui lòng chọn góp ý");
            }
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnChiTietGY;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel pnlCenter;
    private javax.swing.JPanel pnlTop;
    private javax.swing.JTable tblGopY;
    // End of variables declaration//GEN-END:variables
}
