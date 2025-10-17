package GUI;

import BUS.NhomQuyenBUS;
import DTO.NhomQuyenDTO;
import GUI.NQuyen.ChiTietNQuyen;
import GUI.NQuyen.SuaNQuyen;
import GUI.NQuyen.ThemNQuyen;
import com.formdev.flatlaf.extras.FlatSVGIcon;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.IOException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;


public class NhomQuyen extends javax.swing.JPanel implements ActionListener {

    private final Color hoverColor = new Color(187, 222, 251);
    Color BackgroundColor = new Color(240, 247, 250);
    NhomQuyenBUS nhomQuyenBUS = new NhomQuyenBUS();
    ArrayList<NhomQuyenDTO> listNhomQuyenDTOs = nhomQuyenBUS.getAllNhomQuyen();
    ThemNQuyen themNQuyen;
    SuaNQuyen suaNQuyen;
    ChiTietNQuyen chiTietNQuyen;
    

    public NhomQuyen(ArrayList<Integer> arr) throws IOException {
        initComponents();
        if(arr.get(0) == 0) btnThem.setEnabled(false);
        if(arr.get(1) == 0) btnSua.setEnabled(false);
        if(arr.get(2) == 0) btnXoa.setEnabled(false);
        if(arr.get(3) == 0) btnChiTiet.setEnabled(false);
        this.setOpaque(false);
        this.setBorder(new EmptyBorder(10, 10, 10, 10));
        setPreferredSize(new Dimension(1200, 800));

        pnlCenter.setBorder(new EmptyBorder(20, 0, 0, 0));

        pnlCenter.setBackground(BackgroundColor);

        addIcon();
        tblNhomQuyen.setFocusable(false);
        tblNhomQuyen.setDefaultEditor(Object.class, null); // set ko cho sửa dữ liệu trên table
        tblNhomQuyen.getColumnModel().getColumn(1).setPreferredWidth(180);
        tblNhomQuyen.setFocusable(false);
        tblNhomQuyen.setAutoCreateRowSorter(true);

        btnThem.addActionListener(this);
        btnSua.addActionListener(this);
        btnXoa.addActionListener(this);
        btnChiTiet.addActionListener(this);

        addHoverBtn();

        hienThiListNhomQuyen(listNhomQuyenDTOs);

        JScrollPane scrollPane = new JScrollPane(pnlTop);
//        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.setBorder(null);
        this.add(scrollPane, java.awt.BorderLayout.NORTH);
    }

    public void hienThiListNhomQuyen(ArrayList<NhomQuyenDTO> listNhomQuyenDTOs) {
        DefaultTableModel model = (DefaultTableModel) tblNhomQuyen.getModel();
        model.setRowCount(0);
        for (NhomQuyenDTO nhomQuyenDTO : listNhomQuyenDTOs) {
            Object[] row = {
                nhomQuyenDTO.getManhomquyen(),
                nhomQuyenDTO.getTennhomquyen()};
            model.addRow(row);
        }

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);

        for (int i = 0; i < tblNhomQuyen.getColumnCount(); i++) {
            tblNhomQuyen.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }
    }
    
    public void hienThiListNhomQuyen() {
        NhomQuyenBUS nqbus = new NhomQuyenBUS();
        ArrayList<NhomQuyenDTO> ds = nqbus.getAllNhomQuyen();
        DefaultTableModel model = (DefaultTableModel) tblNhomQuyen.getModel();
        model.setRowCount(0);
        for (NhomQuyenDTO nhomQuyenDTO : ds) {
            Object[] row = {
                nhomQuyenDTO.getManhomquyen(),
                nhomQuyenDTO.getTennhomquyen()};
            model.addRow(row);
        }

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);

        for (int i = 0; i < tblNhomQuyen.getColumnCount(); i++) {
            tblNhomQuyen.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }
    }

    private void addIcon() {
        btnThem.setIcon(new FlatSVGIcon("./icon/add.svg"));
        btnSua.setIcon(new FlatSVGIcon("./icon/edit.svg"));
        btnXoa.setIcon(new FlatSVGIcon("./icon/delete.svg"));
        btnChiTiet.setIcon(new FlatSVGIcon("./icon/detail.svg"));
    }

    private void addHoverBtn() {
        addHoverEffect(btnThem);
        addHoverEffect(btnXoa);
        addHoverEffect(btnChiTiet);
        addHoverEffect(btnSua);
    }

    private void addHoverEffect(JButton button) {
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                if (!button.isSelected()) {
                    button.setBackground(hoverColor); // Khi di chuột vào, đổi màu nền 
                }
            }

            @Override
            public void mouseExited(MouseEvent e) {
                if (!button.isSelected()) {
                    button.setBackground(Color.WHITE); // Khi di chuột ra khỏi, đổi lại màu nền mặc định
                }
            }
        });
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlTop = new javax.swing.JPanel();
        btnThem = new javax.swing.JButton();
        btnSua = new javax.swing.JButton();
        btnXoa = new javax.swing.JButton();
        btnChiTiet = new javax.swing.JButton();
        pnlCenter = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblNhomQuyen = new javax.swing.JTable();

        setPreferredSize(new java.awt.Dimension(1200, 800));
        setLayout(new java.awt.BorderLayout());

        pnlTop.setBackground(new java.awt.Color(255, 255, 255));
        pnlTop.setPreferredSize(new java.awt.Dimension(1000, 80));

        btnThem.setText("Thêm");
        btnThem.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnThem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnThemActionPerformed(evt);
            }
        });
        pnlTop.add(btnThem);

        btnSua.setText("Sửa");
        btnSua.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnSua.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSuaActionPerformed(evt);
            }
        });
        pnlTop.add(btnSua);

        btnXoa.setText("Xóa");
        btnXoa.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnXoa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXoaActionPerformed(evt);
            }
        });
        pnlTop.add(btnXoa);

        btnChiTiet.setText("Chi tiết");
        btnChiTiet.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnChiTiet.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnChiTietActionPerformed(evt);
            }
        });
        pnlTop.add(btnChiTiet);

        add(pnlTop, java.awt.BorderLayout.NORTH);

        pnlCenter.setPreferredSize(new java.awt.Dimension(1200, 700));

        tblNhomQuyen.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Mã nhóm quyền", "Tên nhóm quyền"
            }
        ));
        tblNhomQuyen.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblNhomQuyenMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tblNhomQuyen);

        javax.swing.GroupLayout pnlCenterLayout = new javax.swing.GroupLayout(pnlCenter);
        pnlCenter.setLayout(pnlCenterLayout);
        pnlCenterLayout.setHorizontalGroup(
            pnlCenterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 1287, Short.MAX_VALUE)
        );
        pnlCenterLayout.setVerticalGroup(
            pnlCenterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 720, Short.MAX_VALUE)
        );

        add(pnlCenter, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void tblNhomQuyenMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblNhomQuyenMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_tblNhomQuyenMouseClicked

    private void btnThemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThemActionPerformed
        themNQuyen = new ThemNQuyen(this);
        themNQuyen.setVisible(true);
    }//GEN-LAST:event_btnThemActionPerformed

    private void btnXoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXoaActionPerformed
        // TODO add your handling code here:
        if(tblNhomQuyen.getSelectedRow() != -1){
            int row = tblNhomQuyen.getSelectedRow();
            TableModel model = tblNhomQuyen.getModel();
            int maNC = Integer.parseInt(model.getValueAt(row, 0).toString());
            if (maNC == 1 || maNC == 2) {
                JOptionPane.showMessageDialog(null, "Không thể xoá nhóm quyền này !", "Thông báo", JOptionPane.WARNING_MESSAGE);
                return;
            }
            nhomQuyenBUS = new NhomQuyenBUS();
            boolean thanhCong = nhomQuyenBUS.xoaNhomQuyen(maNC);
            if (thanhCong) {
                JOptionPane.showMessageDialog(null, "Xóa nhóm quyền thành công");
                listNhomQuyenDTOs = nhomQuyenBUS.getAllNhomQuyen();
                hienThiListNhomQuyen(listNhomQuyenDTOs);
            } else {
                JOptionPane.showMessageDialog(null, "Xóa nhóm quyền lỗi");
            }
        } else {
            JOptionPane.showMessageDialog(null, "Vui lòng chọn nhóm quyền");
        }
    }//GEN-LAST:event_btnXoaActionPerformed

    private void btnSuaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSuaActionPerformed
        // TODO add your handling code here:
        if(tblNhomQuyen.getSelectedRow() != -1){
            int row = tblNhomQuyen.getSelectedRow();
            TableModel model = tblNhomQuyen.getModel();
            int maNC = Integer.parseInt(model.getValueAt(row, 0).toString());
            suaNQuyen = new SuaNQuyen(maNC, this);
            suaNQuyen.setVisible(true);
       } else {
           JOptionPane.showMessageDialog(null, "Vui lòng chọn nhóm quyền");
       }
        
    }//GEN-LAST:event_btnSuaActionPerformed

    private void btnChiTietActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnChiTietActionPerformed
        // TODO add your handling code here:
        if(tblNhomQuyen.getSelectedRow() != -1){
            int row = tblNhomQuyen.getSelectedRow();
            TableModel model = tblNhomQuyen.getModel();
            int maNC = Integer.parseInt(model.getValueAt(row, 0).toString());
            chiTietNQuyen = new ChiTietNQuyen(maNC);
            chiTietNQuyen.setVisible(true);
       } else {
           JOptionPane.showMessageDialog(null, "Vui lòng chọn nhóm quyền");
       }
    }//GEN-LAST:event_btnChiTietActionPerformed

    @Override
    public void actionPerformed(ActionEvent e) {
        
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnChiTiet;
    private javax.swing.JButton btnSua;
    private javax.swing.JButton btnThem;
    private javax.swing.JButton btnXoa;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JPanel pnlCenter;
    private javax.swing.JPanel pnlTop;
    private javax.swing.JTable tblNhomQuyen;
    // End of variables declaration//GEN-END:variables
}
