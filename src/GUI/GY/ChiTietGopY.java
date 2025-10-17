package GUI.GY;

import BUS.GopYBUS;
import DAO.GopYDAO;
import DTO.GopYDTO;
import GUI.GhiNhanGopY;
import com.formdev.flatlaf.FlatIntelliJLaf;
import com.formdev.flatlaf.FlatLaf;
import com.formdev.flatlaf.fonts.roboto.FlatRobotoFont;
import java.awt.Font;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Enumeration;
import javax.swing.AbstractButton;
import javax.swing.ButtonGroup;
import javax.swing.ButtonModel;
import javax.swing.JOptionPane;

public class ChiTietGopY extends javax.swing.JFrame {
    
    private GopYDTO gopYDTO;
    private ArrayList<GopYDTO> listGhiNhanGopY = GopYBUS.getInstance().getAllGopy();
    GhiNhanGopY ghiNhanGopY;
    
    public ChiTietGopY() {
        initComponents();
        lblTitle.setFont(new Font("Tahoma", Font.BOLD, 20));
        this.setLocationRelativeTo(null);
        this.setResizable(false);
        FlatRobotoFont.install();
        FlatLaf.setPreferredFontFamily(FlatRobotoFont.FAMILY);
        FlatLaf.setPreferredLightFontFamily(FlatRobotoFont.FAMILY_LIGHT);
        FlatLaf.setPreferredSemiboldFontFamily(FlatRobotoFont.FAMILY_SEMIBOLD);
        FlatIntelliJLaf.registerCustomDefaultsSource("style");
        FlatIntelliJLaf.setup();
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
    }

    public ChiTietGopY(GopYDTO gopYDTO , GhiNhanGopY ghiNhanGopY) {
        initComponents();
        this.ghiNhanGopY = ghiNhanGopY;
        lblTitle.setFont(new Font("Tahoma", Font.BOLD, 20));
        this.setLocationRelativeTo(null);
        this.setResizable(false);
        FlatRobotoFont.install();
        FlatLaf.setPreferredFontFamily(FlatRobotoFont.FAMILY);
        FlatLaf.setPreferredLightFontFamily(FlatRobotoFont.FAMILY_LIGHT);
        FlatLaf.setPreferredSemiboldFontFamily(FlatRobotoFont.FAMILY_SEMIBOLD);
        FlatIntelliJLaf.registerCustomDefaultsSource("style");
        FlatIntelliJLaf.setup();
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        printSelectedRadioButton(buttonGroup4);
        txtNguoiGui.setEditable(false);
        txtTieuDe.setEditable(false);
        txtNoiDung.setEditable(false);
        txtNgayGui.setEditable(false);
        this.gopYDTO = gopYDTO;
        LoadDuLieu(gopYDTO);

//        gopYDTO.getManv();
    }

    public void printSelectedRadioButton(ButtonGroup btnGroup) {
        Enumeration<AbstractButton> buttons = btnGroup.getElements();
        while (buttons.hasMoreElements()) {
            AbstractButton button = buttons.nextElement();
            if (button.isSelected()) {
                System.out.println("Selected Radio Button: " + button.getText());
                break;
            }
        }
    }

    private void LoadDuLieu(GopYDTO gopYDTO) {
        txtNguoiGui.setText(GopYBUS.getInstance().getNameById(gopYDTO.getMaGopY()));
        txtTieuDe.setText(gopYDTO.getTieude());
        txtNoiDung.setText(gopYDTO.getNoidung());
        txtNgayGui.setText(gopYDTO.getNgaygui());
        if (gopYDTO.getTrangthai() == 1) {
            jRadioButtonXemSau.setSelected(true);
        } else {
            jRadioButtonDaXem.setSelected(true);
        }
    }

    private GopYDTO update() {
        String tieude = txtTieuDe.getText();
        String noidung = txtNoiDung.getText();
        String ngaygui = txtNgayGui.getText();
        int trangthai = jRadioButtonXemSau.isSelected() ? 1 : 0;
        int maGopY = gopYDTO.getMaGopY(); 
        GopYDTO gopYDTO = new GopYDTO(maGopY, tieude, noidung, this.gopYDTO.getNguoigui(), ngaygui, trangthai);
        boolean isUpdated = GopYBUS.getInstance().updateGopY(gopYDTO);
        if (isUpdated) {
            JOptionPane.showMessageDialog(null, "Cập nhật thành công!");
            ghiNhanGopY.hienThiListGhiNhanGopY();
            dispose();
        } else {
            JOptionPane.showMessageDialog(null, "Cập nhật thất bại!");
        }
        return gopYDTO; 
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup4 = new javax.swing.ButtonGroup();
        pnlTop = new javax.swing.JPanel();
        lblTitle = new javax.swing.JLabel();
        pnlCenter = new javax.swing.JPanel();
        txtNgayGui = new javax.swing.JTextField();
        btnUpdate = new javax.swing.JButton();
        lblTenNV = new javax.swing.JLabel();
        lblNgaySinh = new javax.swing.JLabel();
        lbNoiDung = new javax.swing.JLabel();
        lbNgayGui = new javax.swing.JLabel();
        txtNguoiGui = new javax.swing.JTextField();
        jRadioButtonXemSau = new javax.swing.JRadioButton();
        lbNgayGui1 = new javax.swing.JLabel();
        jRadioButtonDaXem = new javax.swing.JRadioButton();
        btnCancel = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtTieuDe = new javax.swing.JTextArea();
        jScrollPane2 = new javax.swing.JScrollPane();
        txtNoiDung = new javax.swing.JTextArea();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        pnlTop.setBackground(new java.awt.Color(204, 51, 0));

        lblTitle.setBackground(new java.awt.Color(0, 102, 204));
        lblTitle.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(255, 255, 255));
        lblTitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitle.setText("CHI TIẾT GÓP Ý ");

        javax.swing.GroupLayout pnlTopLayout = new javax.swing.GroupLayout(pnlTop);
        pnlTop.setLayout(pnlTopLayout);
        pnlTopLayout.setHorizontalGroup(
            pnlTopLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblTitle, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        pnlTopLayout.setVerticalGroup(
            pnlTopLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTopLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblTitle, javax.swing.GroupLayout.DEFAULT_SIZE, 41, Short.MAX_VALUE)
                .addContainerGap())
        );

        txtNgayGui.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtNgayGui.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNgayGuiActionPerformed(evt);
            }
        });

        btnUpdate.setBackground(new java.awt.Color(0, 102, 255));
        btnUpdate.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnUpdate.setForeground(new java.awt.Color(255, 255, 255));
        btnUpdate.setText("Lưu thông tin");
        btnUpdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUpdateActionPerformed(evt);
            }
        });

        lblTenNV.setText("Người gửi ");

        lblNgaySinh.setText("Tiêu đề");

        lbNoiDung.setText("Nội dung");

        lbNgayGui.setText("Ngày gửi");

        txtNguoiGui.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtNguoiGui.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNguoiGuiActionPerformed(evt);
            }
        });

        buttonGroup4.add(jRadioButtonXemSau);
        jRadioButtonXemSau.setText("Xem sau");
        jRadioButtonXemSau.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jRadioButtonXemSauActionPerformed(evt);
            }
        });

        lbNgayGui1.setText("Trạng thái");

        buttonGroup4.add(jRadioButtonDaXem);
        jRadioButtonDaXem.setText("Đã xem");
        jRadioButtonDaXem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jRadioButtonDaXemActionPerformed(evt);
            }
        });

        btnCancel.setBackground(new java.awt.Color(204, 0, 102));
        btnCancel.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnCancel.setForeground(new java.awt.Color(255, 255, 255));
        btnCancel.setText("Hủy bỏ");
        btnCancel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelActionPerformed(evt);
            }
        });

        txtTieuDe.setColumns(20);
        txtTieuDe.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtTieuDe.setLineWrap(true);
        txtTieuDe.setRows(5);
        txtTieuDe.setWrapStyleWord(true);
        jScrollPane1.setViewportView(txtTieuDe);

        txtNoiDung.setColumns(20);
        txtNoiDung.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtNoiDung.setLineWrap(true);
        txtNoiDung.setRows(5);
        txtNoiDung.setWrapStyleWord(true);
        jScrollPane2.setViewportView(txtNoiDung);

        javax.swing.GroupLayout pnlCenterLayout = new javax.swing.GroupLayout(pnlCenter);
        pnlCenter.setLayout(pnlCenterLayout);
        pnlCenterLayout.setHorizontalGroup(
            pnlCenterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCenterLayout.createSequentialGroup()
                .addGroup(pnlCenterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlCenterLayout.createSequentialGroup()
                        .addGap(58, 58, 58)
                        .addComponent(btnUpdate, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(28, 28, 28)
                        .addComponent(btnCancel, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnlCenterLayout.createSequentialGroup()
                        .addGap(46, 46, 46)
                        .addGroup(pnlCenterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(lbNgayGui, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(pnlCenterLayout.createSequentialGroup()
                                .addGroup(pnlCenterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lbNgayGui1, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(pnlCenterLayout.createSequentialGroup()
                                        .addGap(100, 100, 100)
                                        .addComponent(jRadioButtonDaXem)))
                                .addGap(40, 40, 40)
                                .addComponent(jRadioButtonXemSau))
                            .addComponent(txtNguoiGui)
                            .addComponent(lblTenNV, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lbNoiDung, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblNgaySinh)
                            .addComponent(jScrollPane1)
                            .addComponent(jScrollPane2)
                            .addComponent(txtNgayGui, javax.swing.GroupLayout.PREFERRED_SIZE, 351, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(54, Short.MAX_VALUE))
        );
        pnlCenterLayout.setVerticalGroup(
            pnlCenterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCenterLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(lblTenNV)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtNguoiGui, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lblNgaySinh)
                .addGap(8, 8, 8)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lbNoiDung)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(lbNgayGui)
                .addGap(8, 8, 8)
                .addComponent(txtNgayGui, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(pnlCenterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbNgayGui1)
                    .addComponent(jRadioButtonDaXem)
                    .addComponent(jRadioButtonXemSau))
                .addGap(31, 31, 31)
                .addGroup(pnlCenterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnUpdate, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCancel, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(58, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlTop, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(pnlCenter, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pnlTop, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(pnlCenter, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateActionPerformed
        update();
    }//GEN-LAST:event_btnUpdateActionPerformed

    private void txtNgayGuiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNgayGuiActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNgayGuiActionPerformed

    private void jRadioButtonXemSauActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jRadioButtonXemSauActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jRadioButtonXemSauActionPerformed

    private void jRadioButtonDaXemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jRadioButtonDaXemActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jRadioButtonDaXemActionPerformed

    private void btnCancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelActionPerformed
        dispose();
    }//GEN-LAST:event_btnCancelActionPerformed

    private void txtNguoiGuiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNguoiGuiActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNguoiGuiActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCancel;
    private javax.swing.JButton btnUpdate;
    private javax.swing.ButtonGroup buttonGroup4;
    private javax.swing.JRadioButton jRadioButtonDaXem;
    private javax.swing.JRadioButton jRadioButtonXemSau;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lbNgayGui;
    private javax.swing.JLabel lbNgayGui1;
    private javax.swing.JLabel lbNoiDung;
    private javax.swing.JLabel lblNgaySinh;
    private javax.swing.JLabel lblTenNV;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JPanel pnlCenter;
    private javax.swing.JPanel pnlTop;
    private javax.swing.JTextField txtNgayGui;
    private javax.swing.JTextField txtNguoiGui;
    private javax.swing.JTextArea txtNoiDung;
    private javax.swing.JTextArea txtTieuDe;
    // End of variables declaration//GEN-END:variables
}
