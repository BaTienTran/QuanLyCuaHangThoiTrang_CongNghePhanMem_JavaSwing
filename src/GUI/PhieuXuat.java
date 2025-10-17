package GUI;

import BUS.KhachHangBUS;
import BUS.NhanVienBUS;
import BUS.PhieuXuatBUS;
import DAO.PhieuXuatDAO;
import DTO.ChiTietPhieuXuatDTO;
import DTO.PhieuNhapDTO;
import DTO.PhieuXuatDTO;
import DTO.TaiKhoanDTO;
import GUI.Component.Export.JTableExporter;
import GUI.Component.ShowCBB;
import GUI.PXuat.ChiTietPhieuXuat;
import GUI.Panel.TaoPhieuNhap;
import GUI.Panel.TaoPhieuXuatt;
import Utils.CheckPrice;
import Utils.DateUtils;
import com.formdev.flatlaf.extras.FlatSVGIcon;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.io.IOException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.stream.Collectors;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
/**
 *
 * @author ADMIN
 */
public class PhieuXuat extends javax.swing.JPanel implements ActionListener, PropertyChangeListener, KeyListener, ItemListener {

    private DefaultTableModel tblModel;
    KhachHangBUS khachHangBUS;
    NhanVienBUS nhanVienBUS;
    PhieuXuat phieuXuat;
    TaiKhoanDTO taiKhoanDTO;
    TaoPhieuNhap taoPhieuNhap;
    PhieuXuatDAO phieuXuatDAO;
    ChiTietPhieuXuatDTO chiTietPhieuXuatDTO;
    ChiTietPhieuXuat chiTietPhieuXuat;
    ShowCBB showCBB = new ShowCBB();
    PhieuXuatBUS phieuXuatBUS = new PhieuXuatBUS();
    ArrayList<PhieuXuatDTO> selectedPXproducts;
    ArrayList<PhieuXuatDTO> arr = phieuXuatBUS.getAllPhieuXuat();
    /**
     * Creates new form PhieuXuat
     */
    public PhieuXuat() {
        initComponents();
        addIcon();
        tblPhieuxuat.setFocusable(false);
        tblPhieuxuat.setDefaultEditor(Object.class, null); // set ko cho sửa dữ liệu trên table
        tblPhieuxuat.setFocusable(false);
        tblPhieuxuat.setAutoCreateRowSorter(true);

        tblModel = (DefaultTableModel) tblPhieuxuat.getModel();
        this.selectedPXproducts = phieuXuatBUS.getAllPhieuXuat();
        loadDataTable(this.selectedPXproducts);

        showCBB.CBBKhachHang(comboboxKH);
        showCBB.CBBNhanVienNhap(comboboxNV);

        btnChiTietPX.addActionListener(this);
        btnHuyPX.addActionListener(this);
        comboboxKH.addItemListener(this);
        comboboxNV.addItemListener(this);
        datengaybatdau.addPropertyChangeListener(this);
        datengayketthuc.addPropertyChangeListener(this);
        txtminprice.addKeyListener(this);
        txtmaxprice.addKeyListener(this);

        txtTimKiem.putClientProperty("JTextField.placeholderText", "Tên khách hàng, mã phiếu xuất...");
        txtTimKiem.putClientProperty("JTextField.showClearButton", true);
        txtTimKiem.putClientProperty("JTextField.leadingIcon", new FlatSVGIcon("./icon/search.svg"));
        txtTimKiem.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(java.awt.event.KeyEvent evt) {
                OnSearch();
                System.out.println(txtTimKiem.getText());
            }
        });
        btnXuatExcelPX.addActionListener((ActionEvent e) -> {
            try {
                JTableExporter.exportJTableToExcel(tblPhieuxuat);
            } catch (IOException ex) {
                java.util.logging.Logger.getLogger(PhieuXuat.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
            }
        });

    }
    
    public PhieuXuat(TaiKhoanDTO taiKhoanDTO, ArrayList<Integer> arr) {
        initComponents();
        this.taiKhoanDTO = taiKhoanDTO;
        if(arr.get(0) == 0) btnThemPX.setEnabled(false);
        if(arr.get(2) == 0) btnHuyPX.setEnabled(false);
        if(arr.get(3) == 0) btnChiTietPX.setEnabled(false);
        addIcon();
        tblPhieuxuat.setFocusable(false);
        tblPhieuxuat.setDefaultEditor(Object.class, null); // set ko cho sửa dữ liệu trên table
        tblPhieuxuat.setFocusable(false);
        tblPhieuxuat.setAutoCreateRowSorter(true);

        tblModel = (DefaultTableModel) tblPhieuxuat.getModel();
        this.selectedPXproducts = phieuXuatBUS.getAllPhieuXuat();
        loadDataTable(this.selectedPXproducts);

        showCBB.CBBKhachHang(comboboxKH);
        showCBB.CBBNhanVienNhap(comboboxNV);

        btnChiTietPX.addActionListener(this);
        btnHuyPX.addActionListener(this);
        comboboxKH.addItemListener(this);
        comboboxNV.addItemListener(this);
        datengaybatdau.addPropertyChangeListener(this);
        datengayketthuc.addPropertyChangeListener(this);
        txtminprice.addKeyListener(this);
        txtmaxprice.addKeyListener(this);

        txtTimKiem.putClientProperty("JTextField.placeholderText", "Tên khách hàng, mã phiếu xuất...");
        txtTimKiem.putClientProperty("JTextField.showClearButton", true);
        txtTimKiem.putClientProperty("JTextField.leadingIcon", new FlatSVGIcon("./icon/search.svg"));
        txtTimKiem.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(java.awt.event.KeyEvent evt) {
                System.out.println(txtTimKiem.getText());
                searchAndFilterData();
            }
        });
        btnXuatExcelPX.addActionListener((ActionEvent e) -> {
            try {
                JTableExporter.exportJTableToExcel(tblPhieuxuat);
            } catch (IOException ex) {
                java.util.logging.Logger.getLogger(PhieuXuat.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
            }
        });

    }
    

    public PhieuXuat(TaiKhoanDTO taiKhoanDTO) {
        initComponents();
        addIcon();
        tblPhieuxuat.setFocusable(false);
        tblPhieuxuat.setDefaultEditor(Object.class, null); // set ko cho sửa dữ liệu trên table
        tblPhieuxuat.setFocusable(false);
        tblPhieuxuat.setAutoCreateRowSorter(true);

        tblModel = (DefaultTableModel) tblPhieuxuat.getModel();
        this.selectedPXproducts = phieuXuatBUS.getAllPhieuXuat();
        loadDataTable(this.selectedPXproducts);

        showCBB.CBBKhachHang(comboboxKH);
        showCBB.CBBNhanVienNhap(comboboxNV);
        btnChiTietPX.addActionListener(this);
        btnHuyPX.addActionListener(this);
        comboboxKH.addItemListener(this);
        comboboxNV.addItemListener(this);
        datengaybatdau.addPropertyChangeListener(this);
        datengayketthuc.addPropertyChangeListener(this);
        txtminprice.addKeyListener(this);
        txtmaxprice.addKeyListener(this);

        txtTimKiem.putClientProperty("JTextField.placeholderText", "Tên khách hàng, mã phiếu xuất...");
        txtTimKiem.putClientProperty("JTextField.showClearButton", true);
        txtTimKiem.putClientProperty("JTextField.leadingIcon", new FlatSVGIcon("./icon/search.svg"));
        txtTimKiem.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(java.awt.event.KeyEvent evt) {
                 System.out.println(txtTimKiem.getText());
                    searchAndFilterData();
            }
        });
        btnXuatExcelPX.addActionListener((ActionEvent e) -> {
            try {
                JTableExporter.exportJTableToExcel(tblPhieuxuat);
            } catch (IOException ex) {
                java.util.logging.Logger.getLogger(PhieuXuat.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
            }
        });

    }

    private void addIcon() {
        btnThemPX.setIcon(new FlatSVGIcon("./icon/add.svg"));
        btnChiTietPX.setIcon(new FlatSVGIcon("./icon/edit.svg"));
        btnHuyPX.setIcon(new FlatSVGIcon("./icon/cancel.svg"));
        btnXuatExcelPX.setIcon(new FlatSVGIcon("./icon/export_excel.svg"));
        btnLamMoi.setIcon(new FlatSVGIcon("./icon/refresh.svg"));

    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainContentPX = new javax.swing.JPanel();
        pnlTop = new javax.swing.JPanel();
        btnThemPX = new javax.swing.JButton();
        btnChiTietPX = new javax.swing.JButton();
        btnHuyPX = new javax.swing.JButton();
        btnXuatExcelPX = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        txtTimKiem = new javax.swing.JTextField();
        btnLamMoi = new javax.swing.JButton();
        pnlBottom = new javax.swing.JPanel();
        scpnltable = new javax.swing.JScrollPane();
        tblPhieuxuat = new javax.swing.JTable();
        pnlLoc = new javax.swing.JPanel();
        txtnhacungcap = new javax.swing.JLabel();
        comboboxKH = new javax.swing.JComboBox<>();
        txtnhacungcap1 = new javax.swing.JLabel();
        txtnhacungcap2 = new javax.swing.JLabel();
        comboboxNV = new javax.swing.JComboBox<>();
        txtnhacungcap3 = new javax.swing.JLabel();
        txtnhacungcap4 = new javax.swing.JLabel();
        txtmaxprice = new javax.swing.JTextField();
        txtnhacungcap5 = new javax.swing.JLabel();
        txtminprice = new javax.swing.JTextField();
        datengaybatdau = new com.toedter.calendar.JDateChooser();
        datengayketthuc = new com.toedter.calendar.JDateChooser();
        btnTimKiem = new javax.swing.JButton();

        setLayout(new java.awt.BorderLayout());

        mainContentPX.setBackground(new java.awt.Color(240, 247, 250));
        mainContentPX.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        mainContentPX.setPreferredSize(new java.awt.Dimension(1300, 800));
        mainContentPX.setLayout(new java.awt.BorderLayout());

        pnlTop.setBackground(new java.awt.Color(255, 255, 255));
        pnlTop.setPreferredSize(new java.awt.Dimension(1200, 70));

        btnThemPX.setText("Thêm");
        btnThemPX.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnThemPXActionPerformed(evt);
            }
        });
        pnlTop.add(btnThemPX);

        btnChiTietPX.setText("Chi tiết");
        btnChiTietPX.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnChiTietPXActionPerformed(evt);
            }
        });
        pnlTop.add(btnChiTietPX);

        btnHuyPX.setText("Hủy phiếu");
        btnHuyPX.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHuyPXActionPerformed(evt);
            }
        });
        pnlTop.add(btnHuyPX);

        btnXuatExcelPX.setText("Xuất excel");
        btnXuatExcelPX.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXuatExcelPXActionPerformed(evt);
            }
        });
        pnlTop.add(btnXuatExcelPX);

        jLabel1.setText("Tìm kiếm :");
        pnlTop.add(jLabel1);

        txtTimKiem.setPreferredSize(new java.awt.Dimension(300, 30));
        txtTimKiem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTimKiemActionPerformed(evt);
            }
        });
        pnlTop.add(txtTimKiem);

        btnLamMoi.setText("Làm mới");
        btnLamMoi.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnLamMoi.setPreferredSize(new java.awt.Dimension(130, 60));
        btnLamMoi.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnLamMoiMouseClicked(evt);
            }
        });
        btnLamMoi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLamMoiActionPerformed(evt);
            }
        });
        pnlTop.add(btnLamMoi);

        mainContentPX.add(pnlTop, java.awt.BorderLayout.NORTH);

        pnlBottom.setBackground(new java.awt.Color(240, 247, 250));
        pnlBottom.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 0, 0, 0));

        tblPhieuxuat.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "STT", "Mã xuất phiếu", "Khách hàng", "Nhân viên nhập", "Thời gian", "Tổng tiền"
            }
        ));
        scpnltable.setViewportView(tblPhieuxuat);
        if (tblPhieuxuat.getColumnModel().getColumnCount() > 0) {
            tblPhieuxuat.getColumnModel().getColumn(0).setPreferredWidth(10);
            tblPhieuxuat.getColumnModel().getColumn(1).setPreferredWidth(50);
        }

        pnlLoc.setBackground(new java.awt.Color(255, 255, 255));
        pnlLoc.setPreferredSize(new java.awt.Dimension(270, 700));

        txtnhacungcap.setText("Nhân viên xuất");

        comboboxKH.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Tất cả" }));

        txtnhacungcap1.setText("Đến số tiền (VND)");

        txtnhacungcap2.setText("Từ ngày");

        comboboxNV.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Tất cả" }));

        txtnhacungcap3.setText("Đến ngày");

        txtnhacungcap4.setText("Khách hàng");

        txtmaxprice.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtmaxpriceActionPerformed(evt);
            }
        });

        txtnhacungcap5.setText("Từ số tiền (VND)");

        datengaybatdau.setBackground(new java.awt.Color(255, 255, 255));

        datengayketthuc.setBackground(new java.awt.Color(255, 255, 255));

        btnTimKiem.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/glass_12861007.png"))); // NOI18N
        btnTimKiem.setText("Tìm kiếm");
        btnTimKiem.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnTimKiem.setPreferredSize(new java.awt.Dimension(130, 60));
        btnTimKiem.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnTimKiemMouseClicked(evt);
            }
        });
        btnTimKiem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTimKiemActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlLocLayout = new javax.swing.GroupLayout(pnlLoc);
        pnlLoc.setLayout(pnlLocLayout);
        pnlLocLayout.setHorizontalGroup(
            pnlLocLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlLocLayout.createSequentialGroup()
                .addGroup(pnlLocLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlLocLayout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(pnlLocLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(txtminprice)
                            .addGroup(pnlLocLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(pnlLocLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(txtmaxprice)
                                    .addGroup(pnlLocLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(pnlLocLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(comboboxKH, javax.swing.GroupLayout.Alignment.TRAILING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(txtnhacungcap, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(txtnhacungcap2, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(txtnhacungcap1, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(comboboxNV, javax.swing.GroupLayout.Alignment.TRAILING, 0, 248, Short.MAX_VALUE))
                                        .addComponent(txtnhacungcap3, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addComponent(txtnhacungcap4, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(txtnhacungcap5, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(datengaybatdau, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(datengayketthuc, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(pnlLocLayout.createSequentialGroup()
                        .addGap(66, 66, 66)
                        .addComponent(btnTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(22, Short.MAX_VALUE))
        );
        pnlLocLayout.setVerticalGroup(
            pnlLocLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlLocLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(txtnhacungcap4, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(comboboxKH, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(29, 29, 29)
                .addComponent(txtnhacungcap, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(comboboxNV, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(35, 35, 35)
                .addComponent(txtnhacungcap2, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(datengaybatdau, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(35, 35, 35)
                .addComponent(txtnhacungcap3, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(datengayketthuc, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(35, 35, 35)
                .addComponent(txtnhacungcap5, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtminprice, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(35, 35, 35)
                .addComponent(txtnhacungcap1, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtmaxprice, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 76, Short.MAX_VALUE)
                .addComponent(btnTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(21, 21, 21))
        );

        javax.swing.GroupLayout pnlBottomLayout = new javax.swing.GroupLayout(pnlBottom);
        pnlBottom.setLayout(pnlBottomLayout);
        pnlBottomLayout.setHorizontalGroup(
            pnlBottomLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlBottomLayout.createSequentialGroup()
                .addComponent(pnlLoc, javax.swing.GroupLayout.PREFERRED_SIZE, 276, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(scpnltable, javax.swing.GroupLayout.DEFAULT_SIZE, 899, Short.MAX_VALUE)
                .addContainerGap())
        );
        pnlBottomLayout.setVerticalGroup(
            pnlBottomLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlBottomLayout.createSequentialGroup()
                .addGroup(pnlBottomLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(scpnltable)
                    .addComponent(pnlLoc, javax.swing.GroupLayout.DEFAULT_SIZE, 684, Short.MAX_VALUE))
                .addContainerGap())
        );

        mainContentPX.add(pnlBottom, java.awt.BorderLayout.CENTER);

        add(mainContentPX, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void txtTimKiemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTimKiemActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTimKiemActionPerformed

    private void btnXuatExcelPXActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXuatExcelPXActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnXuatExcelPXActionPerformed

    private void btnHuyPXActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHuyPXActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnHuyPXActionPerformed

    private void btnChiTietPXActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnChiTietPXActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnChiTietPXActionPerformed

    private void btnThemPXActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThemPXActionPerformed
        // Ẩn các thành phần hiện tại
        //mainContentPN.setVisible(false);
        pnlBottom.setVisible(false);
        pnlLoc.setVisible(false);
        pnlTop.setVisible(false);
        // Tạo một thể hiện của panel từ file java khác
        TaoPhieuXuatt taoPhieuXuat = new TaoPhieuXuatt(taiKhoanDTO);

        // Thêm taoPhieuNhap vào mainContentPN
        mainContentPX.add(taoPhieuXuat);
        //mainContentPN.setSize(1400, 800);
        // mainContentPN.setVisible(true);
        // Thực hiện cập nhật giao diện cho mainContentPN
        mainContentPX.revalidate();
        mainContentPX.repaint();
    }//GEN-LAST:event_btnThemPXActionPerformed

    private void btnLamMoiMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnLamMoiMouseClicked
        if (!btnLamMoi.isSelected()) {
            btnLamMoi.setBackground(Color.WHITE);
        } else {
            btnLamMoi.setBackground(Color.BLUE);
        }
    }//GEN-LAST:event_btnLamMoiMouseClicked

    private void btnLamMoiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLamMoiActionPerformed
        selectedPXproducts = phieuXuatBUS.getAllPhieuXuat();
        loadDataTable(selectedPXproducts);
        setDefaultValue();
    }//GEN-LAST:event_btnLamMoiActionPerformed

    private void txtmaxpriceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtmaxpriceActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtmaxpriceActionPerformed

    private void btnTimKiemMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnTimKiemMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_btnTimKiemMouseClicked

    private void btnTimKiemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTimKiemActionPerformed
        OnSearch();
    }//GEN-LAST:event_btnTimKiemActionPerformed

    //HÀM HIỆN PHIẾU XUẤT LÊN BẢNG
    public void loadDataTable(ArrayList<PhieuXuatDTO> ListPhieuXuat) {
        tblModel.setRowCount(0); // Xóa tất cả các hàng trong bảng
        khachHangBUS = new KhachHangBUS();
        nhanVienBUS = new NhanVienBUS();
        int i = 1;
        for (PhieuXuatDTO px : ListPhieuXuat) {
            String TenKhachHang = khachHangBUS.selectByID(px.getMakh()).getHoten();
            String TenNv = nhanVienBUS.selectByID(px.getManv()).getHoten();
            DecimalFormat decimalFormat = new DecimalFormat("#,### đ"); // Khởi tạo một đối tượng DecimalFormat
            Object[] rowData = {
                i++,
                px.getMaphieuxuat(),
                TenKhachHang,
                TenNv,
                px.getThoigiantao(),
                decimalFormat.format(px.getTongTien())
            };
            tblModel.addRow(rowData); // Thêm hàng mới vào bảng
        }
        // Tạo renderer để căn giữa nội dung ở giữa ô
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);

        // Áp dụng renderer cho từng cột trong bảng
        for (int j = 0; j < tblModel.getColumnCount(); j++) {
            tblPhieuxuat.getColumnModel().getColumn(j).setCellRenderer(centerRenderer);
        }
    }

    //CLICK VÀO BẢNG PHIẾU XUẤT
    private PhieuXuatDTO selectPhieuXuat() {
        int selectedRow = tblPhieuxuat.getSelectedRow();
        PhieuXuatDTO result = null;
        if (selectedRow != -1) {
            //int mapnColumnIndex = taoPhieuNhap.getColumnIndexByName("Mã xuất phiếu", tblPhieuNhap); // Sử dụng đối tượng taoPhieuNhap để gọi phương thức getColumnIndexByName
            int mapn = (int) tblPhieuxuat.getValueAt(selectedRow, 1);
            phieuXuatBUS = new PhieuXuatBUS();
            result = phieuXuatBUS.selectByID(mapn);
        }
        return result;
    }

    //HÀM HỦY PHIẾU NHẬP
    public void DeletePhieuXuat() {
        taoPhieuNhap = new TaoPhieuNhap();
        int selectedRow = tblPhieuxuat.getSelectedRow();
        if (selectedRow != -1) {
            phieuXuatBUS = new PhieuXuatBUS();
            int maspColumnIndex = taoPhieuNhap.getColumnIndexByName("Mã xuất phiếu", tblPhieuxuat);
            int mapx = (int) tblPhieuxuat.getValueAt(selectedRow, maspColumnIndex);
            boolean thanhcong = phieuXuatBUS.DeletePhieuXuat(mapx);
            if (thanhcong) {
                phieuXuatBUS = new PhieuXuatBUS();
                JOptionPane.showMessageDialog(null, "Hủy phiếu thành công");
                selectedPXproducts = phieuXuatBUS.getAllPhieuXuat();
                loadDataTable(selectedPXproducts);
            } else {
                JOptionPane.showMessageDialog(null, "Hủy phiếu xuất lỗi");
            }
        } else {
            JOptionPane.showMessageDialog(null, "Vui lòng chọn phiếu xuất để hủy");
        }
    }
    public void setDefaultValue(){
        txtTimKiem.setText("");
        comboboxKH.setSelectedIndex(0);
        comboboxNV.setSelectedIndex(0);
        datengaybatdau.setDate(null);
        datengayketthuc.setDate(null);
        txtminprice.setText("");
        txtmaxprice.setText("");
        arr = phieuXuatBUS.getAllPhieuXuat();
    }
    //CLICK
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnChiTietPX) {
            if (selectPhieuXuat() != null) {
                chiTietPhieuXuat = new ChiTietPhieuXuat(selectPhieuXuat());
                chiTietPhieuXuat.setLocationRelativeTo(null);
                chiTietPhieuXuat.setVisible(true);
            } else {
                JOptionPane.showMessageDialog(null, "Vui lòng chọn phiếu xuất");
            }
        } else if (e.getSource() == btnHuyPX) {
            int choice = JOptionPane.showConfirmDialog(null, "Bạn có chắc chắn muốn hủy phiếu xuất này?", "Xác nhận hủy", JOptionPane.YES_NO_OPTION);
            if (choice == JOptionPane.YES_OPTION) {
                DeletePhieuXuat();
            }
        }
    }

    @Override
    public void itemStateChanged(ItemEvent e) {
//        if (e.getSource() == comboboxKH || e.getSource() == comboboxNV) {
//            Fillter();
//        }
    }

    @Override
    public void propertyChange(PropertyChangeEvent evt) {
//        if (evt.getSource() == datengaybatdau && "date".equals(evt.getPropertyName())) {
//            Fillter();
//        } else if ("date".equals(evt.getPropertyName()) && evt.getSource() == datengayketthuc) {
//            Fillter();
//        }
    }

    @Override
   public void keyReleased(KeyEvent e) {
//    // Kiểm tra xem nguồn của sự kiện là txtmaxprice hoặc txtminprice
//    if (e.getSource() == txtmaxprice || e.getSource() == txtminprice) {
//        // Kiểm tra xem phím được nhấn có phải là Enter hay không
//        if (e.getKeyCode() == KeyEvent.VK_ENTER) {
//            Fillter(); // Gọi phương thức Fillter
//        }
//    }
}

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {

    }

    public void OnSearch() {
        // Lấy giá trị từ các combo box
        String kh = comboboxKH.getSelectedItem() != null ? comboboxKH.getSelectedItem().toString() : "";
        String nv = comboboxNV.getSelectedItem() != null ? comboboxNV.getSelectedItem().toString() : "";

        // Lấy ngày từ JDateChooser và định dạng sang SQL Date
        Date dateN = datengaybatdau.getDate();
        Date dateK = datengayketthuc.getDate();
        String dateBD = DateUtils.formatToSQLDate(dateN); // Ngày bắt đầu
        String dateKT = DateUtils.formatToSQLDate(dateK); // Ngày kết thúc
        
        System.out.println("Ngày bắt đầu: " + dateBD);
        System.out.println("Ngày kết thúc: " + dateKT);

        // Khởi tạo các biến tiền bắt đầu và tiền kết thúc
        Long[] arrPrice = new Long[]{0L, 0L};
        getPrice(arrPrice);
        System.out.println(arrPrice[0] +" "+arrPrice[1]);
        arr = phieuXuatBUS.findAllPhieuXuat(kh, nv, dateBD, dateKT, arrPrice);
        loadDataTable(arr);
    }
      
      public void getPrice(Long[] arr){
        String minPriceText = txtminprice.getText();
        if (minPriceText != null && !minPriceText.trim().isEmpty()) {
            if (CheckPrice.isNumeric(minPriceText)) {
                arr[0] = Long.parseLong(minPriceText);
            } else {
                JOptionPane.showMessageDialog(null, "Số tiền bắt đầu không hợp lệ.", "Lỗi", JOptionPane.ERROR_MESSAGE);
                txtminprice.requestFocus();
                return;
            }
        }

        // Kiểm tra và chuyển đổi `txtmaxprice` nếu có giá trị
        String maxPriceText = txtmaxprice.getText();
        if (maxPriceText != null && !maxPriceText.trim().isEmpty()) {
            if (CheckPrice.isNumeric(maxPriceText)) {
                arr[1] = Long.parseLong(maxPriceText);
            } else {
                JOptionPane.showMessageDialog(null, "Số tiền kết thúc không hợp lệ.", "Lỗi", JOptionPane.ERROR_MESSAGE);
                txtmaxprice.requestFocus();
                return;
            }
        }
        if (arr[0] > 0 && arr[1] > 0 && arr[0] > arr[1]) {
            JOptionPane.showMessageDialog(null, "Số tiền bắt đầu không thể lớn hơn số tiền kết thúc.", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }
    }
      
      
     public void searchAndFilterData() {
        String keyword = txtTimKiem.getText().trim().toLowerCase();  // Lấy từ khóa tìm kiếm từ ô nhập liệu

        // Nếu từ khóa tìm kiếm là rỗng, hiển thị tất cả dữ liệu
        if (keyword.isEmpty()) {
            loadDataTable(arr);  // Hiển thị tất cả dữ liệu nếu không có từ khóa
        } else {
            // Lọc dữ liệu theo mã phiếu nhập (số) và tên nhà cung cấp (lấy từ mã nhà cung cấp)
            ArrayList<PhieuXuatDTO> filteredList = (ArrayList<PhieuXuatDTO>) arr.stream()
                    .filter(item -> {
                        boolean isMatch = false;

                        // Lọc theo mã phiếu nhập (số)
                        if (CheckPrice.isNumeric(keyword)) {
                            long maPhieuXuat = Long.parseLong(keyword);
                            if (item.getMaphieuxuat() == maPhieuXuat) {
                                isMatch = true;
                            }
                        }

                        // Lọc theo tên nhà cung cấp (dựa trên mã nhà cung cấp)
                        int maKH = item.getMakh();
                        String tenNCC = khachHangBUS.selectByID(maKH).getHoten();
                        if (tenNCC != null && tenNCC.toLowerCase().contains(keyword)) {
                            isMatch = true;
                        }

                        return isMatch;
                    })
                    .collect(Collectors.toList());

            loadDataTable(filteredList);
        }
    }

    public boolean validateSelectDate() {
        Date time_start = datengaybatdau.getDate();
        Date time_end = datengayketthuc.getDate();

        Date current_date = new Date();
        if (time_start != null && time_start.after(current_date)) {
            JOptionPane.showMessageDialog(this, "Ngày bắt đầu không được lớn hơn ngày hiện tại", "Lỗi !", JOptionPane.ERROR_MESSAGE);
            datengaybatdau.setCalendar(null);
            return false;
        }
        if (time_end != null && time_end.after(current_date)) {
            JOptionPane.showMessageDialog(this, "Ngày kết thúc không được lớn hơn ngày hiện tại", "Lỗi !", JOptionPane.ERROR_MESSAGE);
            datengayketthuc.setCalendar(null);
            return false;
        }
        if (time_start != null && time_end != null && time_start.after(time_end)) {
            JOptionPane.showMessageDialog(this, "Ngày kết thúc phải lớn hơn ngày bắt đầu", "Lỗi !", JOptionPane.ERROR_MESSAGE);
            datengayketthuc.setCalendar(null);
            return false;
        }
        return true;
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnChiTietPX;
    private javax.swing.JButton btnHuyPX;
    private javax.swing.JButton btnLamMoi;
    private javax.swing.JButton btnThemPX;
    private javax.swing.JButton btnTimKiem;
    private javax.swing.JButton btnXuatExcelPX;
    private javax.swing.JComboBox<String> comboboxKH;
    private javax.swing.JComboBox<String> comboboxNV;
    private com.toedter.calendar.JDateChooser datengaybatdau;
    private com.toedter.calendar.JDateChooser datengayketthuc;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel mainContentPX;
    private javax.swing.JPanel pnlBottom;
    private javax.swing.JPanel pnlLoc;
    private javax.swing.JPanel pnlTop;
    private javax.swing.JScrollPane scpnltable;
    public javax.swing.JTable tblPhieuxuat;
    private javax.swing.JTextField txtTimKiem;
    private javax.swing.JTextField txtmaxprice;
    private javax.swing.JTextField txtminprice;
    private javax.swing.JLabel txtnhacungcap;
    private javax.swing.JLabel txtnhacungcap1;
    private javax.swing.JLabel txtnhacungcap2;
    private javax.swing.JLabel txtnhacungcap3;
    private javax.swing.JLabel txtnhacungcap4;
    private javax.swing.JLabel txtnhacungcap5;
    // End of variables declaration//GEN-END:variables
}
