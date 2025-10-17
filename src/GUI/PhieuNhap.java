package GUI;

import BUS.NhaCungCapBUS;
import BUS.NhanVienBUS;
import BUS.PhieuNhapBUS;
import BUS.SanPhamBUS;
import DAO.NhaCungCapDAO;
import DAO.PhieuNhapDAO;
import DTO.PhieuNhapDTO;
import DTO.SearchDTO;
import DTO.TaiKhoanDTO;
import GUI.Component.BuildTable;
import GUI.Component.Export.JTableExporter;
import GUI.Component.ShowCBB;
import GUI.PNhap.ChiTietPhieuNhap;
import GUI.Panel.TaoPhieuNhap;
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
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.stream.Collectors;
import java.util.ArrayList;
import java.util.Date;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

public class PhieuNhap extends javax.swing.JPanel implements ActionListener, PropertyChangeListener, KeyListener, ItemListener {

    PhieuNhapBUS phieuNhapBUS = new PhieuNhapBUS();
    SanPhamBUS sanPhamBUS = new SanPhamBUS();
    NhanVienBUS nhanVienBUS = new NhanVienBUS();
    PhieuNhapDAO phieuNhapDAO = new PhieuNhapDAO();
    TaoPhieuNhap tpn = new TaoPhieuNhap();
    NhaCungCapDAO nhaCungCapDAO = new NhaCungCapDAO();
    ChiTietPhieuNhap chiTietPhieuNhap = new ChiTietPhieuNhap();
    ShowCBB showCBB = new ShowCBB();
    BuildTable buildTable = new BuildTable();
    TaiKhoanDTO taiKhoanDTO;
    private NhaCungCapBUS nhaCungCapBUS;
    private DefaultTableModel tblModel;
    private TaoPhieuNhap taoPhieuNhap;
    private PhieuNhap phieuNhap;
    ArrayList<PhieuNhapDTO> selectedPNproducts;
    ArrayList<PhieuNhapDTO> arr = phieuNhapBUS.getAllPhieuNhap();
    Main main;
    Color BackgroundColor = new Color(240, 247, 250);

    public PhieuNhap(TaiKhoanDTO taiKhoanDTO) {
        initComponents();
        addIcon();
        mainContentPN.setOpaque(false);
        mainContentPN.setBackground(BackgroundColor);

        tblPhieuNhap.setFocusable(false);
        tblPhieuNhap.setDefaultEditor(Object.class, null);
        tblPhieuNhap.setFocusable(false);
        tblPhieuNhap.setAutoCreateRowSorter(true);
        taoPhieuNhap = new TaoPhieuNhap(); // Khởi tạo đối tượng TaoPhieuNhap
        nhaCungCapBUS = new NhaCungCapBUS();
        nhanVienBUS = new NhanVienBUS();

        btnChiTietPN.addActionListener(this);
        comboboxNCC.addItemListener(this);
        cbxNhanVien.addItemListener(this);
        datengaybatdau.addPropertyChangeListener(this);
        datengayketthuc.addPropertyChangeListener(this);
        txtminprice.addKeyListener(this);
        txtmaxprice.addKeyListener(this);

        showCBB.CBBNhaCungCap(comboboxNCC);
        showCBB.CBBNhanVienNhap(cbxNhanVien);

        // Khởi tạo tblModel
        tblModel = (DefaultTableModel) tblPhieuNhap.getModel();
        this.selectedPNproducts = phieuNhapBUS.getAllPhieuNhap();
        loadDataTalbe(this.selectedPNproducts);

        txtTimKiem.putClientProperty("JTextField.placeholderText", "Tên nhà cung cấp, mã phiếu nhập...");
        txtTimKiem.putClientProperty("JTextField.showClearButton", true);
        txtTimKiem.putClientProperty("JTextField.leadingIcon", new FlatSVGIcon("./icon/search.svg"));
        txtTimKiem.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(java.awt.event.KeyEvent evt) {
                searchAndFilterData();
            }
        });
        btnXuatExcelPN.addActionListener((ActionEvent e) -> {
            try {
                JTableExporter.exportJTableToExcel(tblPhieuNhap);
            } catch (IOException ex) {
                java.util.logging.Logger.getLogger(PhieuNhap.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
            }
        });

    }

    public PhieuNhap(TaiKhoanDTO taiKhoanDTO, ArrayList<Integer> arr) {
        initComponents();
        addIcon();
        this.taiKhoanDTO = taiKhoanDTO;
        if (arr.get(0) == 0) {
            btnThemPN.setEnabled(false);
        }
        if (arr.get(2) == 0) {
            btnHuyPhieu.setEnabled(false);
        }
        if (arr.get(3) == 0) {
            btnChiTietPN.setEnabled(false);
        }
        mainContentPN.setOpaque(false);
        mainContentPN.setBackground(BackgroundColor);

        tblPhieuNhap.setFocusable(false);
        tblPhieuNhap.setDefaultEditor(Object.class, null);
        tblPhieuNhap.setFocusable(false);
        tblPhieuNhap.setAutoCreateRowSorter(true);
        taoPhieuNhap = new TaoPhieuNhap(); // Khởi tạo đối tượng TaoPhieuNhap
        nhaCungCapBUS = new NhaCungCapBUS();
        nhanVienBUS = new NhanVienBUS();

        btnChiTietPN.addActionListener(this);
        comboboxNCC.addItemListener(this);
        cbxNhanVien.addItemListener(this);
        datengaybatdau.addPropertyChangeListener(this);
        datengayketthuc.addPropertyChangeListener(this);
        txtminprice.addKeyListener(this);
        txtmaxprice.addKeyListener(this);

        showCBB.CBBNhaCungCap(comboboxNCC);
        showCBB.CBBNhanVienNhap(cbxNhanVien);

        // Khởi tạo tblModel
        tblModel = (DefaultTableModel) tblPhieuNhap.getModel();
        this.selectedPNproducts = phieuNhapBUS.getAllPhieuNhap();
        loadDataTalbe(this.selectedPNproducts);

        txtTimKiem.putClientProperty("JTextField.placeholderText", "Tên nhà cung cấp, mã phiếu nhập...");
        txtTimKiem.putClientProperty("JTextField.showClearButton", true);
        txtTimKiem.putClientProperty("JTextField.leadingIcon", new FlatSVGIcon("./icon/search.svg"));
        txtTimKiem.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(java.awt.event.KeyEvent evt) {
//                Fillter();
                System.out.println(txtTimKiem.getText());
                searchAndFilterData();
            }
        });
        btnXuatExcelPN.addActionListener((ActionEvent e) -> {
            try {
                JTableExporter.exportJTableToExcel(tblPhieuNhap);
            } catch (IOException ex) {
                java.util.logging.Logger.getLogger(PhieuNhap.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
            }
        });

    }

    public PhieuNhap() {
        initComponents();
        addIcon();

        tblPhieuNhap.setFocusable(false);
        tblPhieuNhap.setDefaultEditor(Object.class, null);
        tblPhieuNhap.setFocusable(false);
        tblPhieuNhap.setAutoCreateRowSorter(true);
        taoPhieuNhap = new TaoPhieuNhap(); // Khởi tạo đối tượng TaoPhieuNhap
        nhaCungCapBUS = new NhaCungCapBUS();

        btnChiTietPN.addActionListener(this);
        comboboxNCC.addItemListener(this);
        cbxNhanVien.addItemListener(this);
        datengaybatdau.addPropertyChangeListener(this);
        datengayketthuc.addPropertyChangeListener(this);
        txtminprice.addKeyListener(this);
        txtmaxprice.addKeyListener(this);

        showCBB.CBBNhaCungCap(comboboxNCC);
        showCBB.CBBNhanVienNhap(cbxNhanVien);

        // Khởi tạo tblModel
        tblModel = (DefaultTableModel) tblPhieuNhap.getModel();
        this.selectedPNproducts = phieuNhapBUS.getAllPhieuNhap();
        loadDataTalbe(this.selectedPNproducts);

        txtTimKiem.putClientProperty("JTextField.placeholderText", "Tên nhà cung cấp, mã phiếu nhập...");
        txtTimKiem.putClientProperty("JTextField.showClearButton", true);
        txtTimKiem.putClientProperty("JTextField.leadingIcon", new FlatSVGIcon("./icon/search.svg"));
        txtTimKiem.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(java.awt.event.KeyEvent evt) {
                OnSearch();
            }
        });
        btnXuatExcelPN.addActionListener((ActionEvent e) -> {
            try {
                JTableExporter.exportJTableToExcel(tblPhieuNhap);
            } catch (IOException ex) {
                java.util.logging.Logger.getLogger(PhieuNhap.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
            }
        });

    }

    private void addIcon() {
        btnThemPN.setIcon(new FlatSVGIcon("./icon/add.svg"));
        btnChiTietPN.setIcon(new FlatSVGIcon("./icon/edit.svg"));
        btnHuyPhieu.setIcon(new FlatSVGIcon("./icon/cancel.svg"));
        btnXuatExcelPN.setIcon(new FlatSVGIcon("./icon/export_excel.svg"));
        btnLamMoi.setIcon(new FlatSVGIcon("./icon/refresh.svg"));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jSeparator1 = new javax.swing.JSeparator();
        mainContentPN = new javax.swing.JPanel();
        pnlTop = new javax.swing.JPanel();
        btnThemPN = new javax.swing.JButton();
        btnChiTietPN = new javax.swing.JButton();
        btnHuyPhieu = new javax.swing.JButton();
        btnXuatExcelPN = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        txtTimKiem = new javax.swing.JTextField();
        btnLamMoi = new javax.swing.JButton();
        pnlBottom = new javax.swing.JPanel();
        scpnlshow = new javax.swing.JScrollPane();
        tblPhieuNhap = new javax.swing.JTable();
        pnlLoc = new javax.swing.JPanel();
        txtnhacungcap = new javax.swing.JLabel();
        comboboxNCC = new javax.swing.JComboBox<>();
        txtnhacungcap1 = new javax.swing.JLabel();
        txtnhacungcap2 = new javax.swing.JLabel();
        cbxNhanVien = new javax.swing.JComboBox<>();
        txtnhacungcap3 = new javax.swing.JLabel();
        txtnhacungcap4 = new javax.swing.JLabel();
        txtmaxprice = new javax.swing.JTextField();
        txtnhacungcap5 = new javax.swing.JLabel();
        txtminprice = new javax.swing.JTextField();
        datengaybatdau = new com.toedter.calendar.JDateChooser();
        datengayketthuc = new com.toedter.calendar.JDateChooser();
        btnTimKiem = new javax.swing.JButton();

        setLayout(new java.awt.BorderLayout());

        mainContentPN.setBackground(new java.awt.Color(240, 247, 250));
        mainContentPN.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        mainContentPN.setPreferredSize(new java.awt.Dimension(1300, 800));
        mainContentPN.setLayout(new java.awt.BorderLayout());

        pnlTop.setBackground(new java.awt.Color(255, 255, 255));
        pnlTop.setPreferredSize(new java.awt.Dimension(1200, 70));

        btnThemPN.setText("Thêm");
        btnThemPN.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnThemPNActionPerformed(evt);
            }
        });
        pnlTop.add(btnThemPN);

        btnChiTietPN.setText("Chi tiết");
        btnChiTietPN.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnChiTietPNActionPerformed(evt);
            }
        });
        pnlTop.add(btnChiTietPN);

        btnHuyPhieu.setText("Hủy phiếu");
        btnHuyPhieu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHuyPhieuActionPerformed(evt);
            }
        });
        pnlTop.add(btnHuyPhieu);

        btnXuatExcelPN.setText("Xuất excel");
        btnXuatExcelPN.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXuatExcelPNActionPerformed(evt);
            }
        });
        pnlTop.add(btnXuatExcelPN);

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

        mainContentPN.add(pnlTop, java.awt.BorderLayout.NORTH);

        pnlBottom.setBackground(new java.awt.Color(240, 247, 250));
        pnlBottom.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 0, 0, 0));

        tblPhieuNhap.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "STT", "Mã phiếu nhập", "Nhà cung cấp", "Nhân viên nhập", "Thời gian", "Tổng tiền"
            }
        ));
        scpnlshow.setViewportView(tblPhieuNhap);
        if (tblPhieuNhap.getColumnModel().getColumnCount() > 0) {
            tblPhieuNhap.getColumnModel().getColumn(0).setPreferredWidth(10);
            tblPhieuNhap.getColumnModel().getColumn(1).setPreferredWidth(50);
        }

        pnlLoc.setBackground(new java.awt.Color(255, 255, 255));
        pnlLoc.setPreferredSize(new java.awt.Dimension(270, 700));

        txtnhacungcap.setText("Nhân viên nhập");

        comboboxNCC.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Tất cả" }));
        comboboxNCC.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                comboboxNCCActionPerformed(evt);
            }
        });

        txtnhacungcap1.setText("Đến số tiền (VND)");

        txtnhacungcap2.setText("Từ ngày");

        cbxNhanVien.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Tất cả" }));

        txtnhacungcap3.setText("Đến ngày");

        txtnhacungcap4.setText("Nhà cung cấp");

        txtmaxprice.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtmaxpriceActionPerformed(evt);
            }
        });
        txtmaxprice.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtmaxpriceKeyPressed(evt);
            }
        });

        txtnhacungcap5.setText("Từ số tiền (VND)");

        txtminprice.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtminpriceActionPerformed(evt);
            }
        });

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
                        .addGroup(pnlLocLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnlLocLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addGroup(pnlLocLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(pnlLocLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                        .addComponent(txtmaxprice)
                                        .addGroup(pnlLocLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(pnlLocLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                                .addComponent(comboboxNCC, javax.swing.GroupLayout.Alignment.TRAILING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addComponent(txtnhacungcap, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addComponent(txtnhacungcap2, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addComponent(txtnhacungcap1, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addComponent(cbxNhanVien, javax.swing.GroupLayout.Alignment.TRAILING, 0, 248, Short.MAX_VALUE))
                                            .addComponent(txtnhacungcap3, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                    .addComponent(txtnhacungcap4, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtnhacungcap5, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addComponent(datengaybatdau, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(datengayketthuc, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addComponent(txtminprice, javax.swing.GroupLayout.PREFERRED_SIZE, 248, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(pnlLocLayout.createSequentialGroup()
                        .addGap(67, 67, 67)
                        .addComponent(btnTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(22, Short.MAX_VALUE))
        );
        pnlLocLayout.setVerticalGroup(
            pnlLocLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlLocLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(txtnhacungcap4, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(comboboxNCC, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(29, 29, 29)
                .addComponent(txtnhacungcap, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cbxNhanVien, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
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
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 80, Short.MAX_VALUE)
                .addComponent(btnTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30))
        );

        javax.swing.GroupLayout pnlBottomLayout = new javax.swing.GroupLayout(pnlBottom);
        pnlBottom.setLayout(pnlBottomLayout);
        pnlBottomLayout.setHorizontalGroup(
            pnlBottomLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlBottomLayout.createSequentialGroup()
                .addComponent(pnlLoc, javax.swing.GroupLayout.PREFERRED_SIZE, 276, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(scpnlshow, javax.swing.GroupLayout.DEFAULT_SIZE, 834, Short.MAX_VALUE)
                .addContainerGap())
        );
        pnlBottomLayout.setVerticalGroup(
            pnlBottomLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlBottomLayout.createSequentialGroup()
                .addGroup(pnlBottomLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pnlLoc, javax.swing.GroupLayout.DEFAULT_SIZE, 697, Short.MAX_VALUE)
                    .addComponent(scpnlshow))
                .addContainerGap())
        );

        mainContentPN.add(pnlBottom, java.awt.BorderLayout.CENTER);

        add(mainContentPN, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void txtTimKiemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTimKiemActionPerformed

    }//GEN-LAST:event_txtTimKiemActionPerformed

    private void btnXuatExcelPNActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXuatExcelPNActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnXuatExcelPNActionPerformed

    private void btnHuyPhieuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHuyPhieuActionPerformed
        int choice = JOptionPane.showConfirmDialog(null, "Bạn có chắc chắn muốn hủy phiếu nhập này?", "Xác nhận hủy", JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            DeletePhieuNhap();
        }
    }//GEN-LAST:event_btnHuyPhieuActionPerformed

    //HÀM HỦY PHIẾU NHẬP
    public void DeletePhieuNhap() {
        taoPhieuNhap = new TaoPhieuNhap();

        int selectedRow = tblPhieuNhap.getSelectedRow();

        if (selectedRow != -1) {
            phieuNhapBUS = new PhieuNhapBUS(); // tạo mới cho thanhcong trong lệnh if này, nếu chỉ tạo 1 cái thì điều kiện xóa sẽ lỗi kết nối sql
            int maspColumnIndex = taoPhieuNhap.getColumnIndexByName("Mã phiếu nhập", tblPhieuNhap);
            int mapn = (int) tblPhieuNhap.getValueAt(selectedRow, maspColumnIndex);
            boolean thanhcong = phieuNhapBUS.DeletePhieuNhap(mapn);
            if (thanhcong) {
                phieuNhapBUS = new PhieuNhapBUS();
                JOptionPane.showMessageDialog(null, "Xóa sản phẩm thành công");
                selectedPNproducts = phieuNhapBUS.getAllPhieuNhap();
                loadDataTalbe(selectedPNproducts);
            } else {
                JOptionPane.showMessageDialog(null, "Xóa sản phẩm lỗi");
            }
        } else {
            JOptionPane.showMessageDialog(null, "Vui lòng chọn phiếu nhập để xóa");
        }
    }

    private void btnChiTietPNActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnChiTietPNActionPerformed
        chiTietPhieuNhap = new ChiTietPhieuNhap();

    }//GEN-LAST:event_btnChiTietPNActionPerformed


    private void btnThemPNActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThemPNActionPerformed
        // Ẩn các thành phần hiện tại
        pnlBottom.setVisible(false);
        pnlLoc.setVisible(false);
        pnlTop.setVisible(false);
        System.out.println(taiKhoanDTO);
        // Tạo một thể hiện của panel từ file java khác
        TaoPhieuNhap taoPhieuNhap = new TaoPhieuNhap(taiKhoanDTO);
        // Thêm taoPhieuNhap vào mainContentPN
        mainContentPN.add(taoPhieuNhap);
        mainContentPN.revalidate();
        mainContentPN.repaint();

    }//GEN-LAST:event_btnThemPNActionPerformed

    private void comboboxNCCActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_comboboxNCCActionPerformed
    }//GEN-LAST:event_comboboxNCCActionPerformed

    private void txtmaxpriceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtmaxpriceActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtmaxpriceActionPerformed

    private void txtmaxpriceKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtmaxpriceKeyPressed
        // TODO add your handling code here:

    }//GEN-LAST:event_txtmaxpriceKeyPressed

    private void btnLamMoiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLamMoiActionPerformed
        // TODO add your handling code here:
        selectedPNproducts = phieuNhapBUS.getAllPhieuNhap();
        loadDataTalbe(selectedPNproducts);
        setDefaultValue();
        
    }//GEN-LAST:event_btnLamMoiActionPerformed
    
    
    private void btnLamMoiMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnLamMoiMouseClicked
        if (!btnLamMoi.isSelected()) {
            btnLamMoi.setBackground(Color.WHITE);
        } else {
            btnLamMoi.setBackground(Color.BLUE);
        }
    }//GEN-LAST:event_btnLamMoiMouseClicked

    private void txtminpriceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtminpriceActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtminpriceActionPerformed

    private void btnTimKiemMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnTimKiemMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_btnTimKiemMouseClicked

    private void btnTimKiemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTimKiemActionPerformed
        OnSearch();
    }//GEN-LAST:event_btnTimKiemActionPerformed

//Hàm hiển thị mảng phiếu nhập
    private void HienThiListPhieuNhap(ArrayList<PhieuNhapDTO> listPhieuNhap) {
        DefaultTableModel model = (DefaultTableModel) tblPhieuNhap.getModel();
        model.setRowCount(0);
        for (PhieuNhapDTO pn : listPhieuNhap) {
            Object[] row = {
                pn.getManhacungcap(),
                pn.getMaphieunhap(),
                pn.getMaNV(),
                pn.getThoigiantao(),
                pn.getTongTien()
            };
            model.addRow(row);
        }

        // Tạo renderer để hiển thị nội dung ở giữa ô
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);

        // Áp dụng renderer cho từng cột trong bảng
        for (int i = 0; i < tblPhieuNhap.getColumnCount(); i++) { // Sửa tblSanPham thành tblPhieuNhap
            tblPhieuNhap.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }
    }

    public void loadDataTalbe(ArrayList<PhieuNhapDTO> listphieunhap) {
        tblModel.setRowCount(0); // Xóa tất cả các hàng trong bảng
        int i = 1;
        for (PhieuNhapDTO pn : listphieunhap) {
            String TenNcc = nhaCungCapBUS.selectByID(pn.getManhacungcap()).getTenncc();
            String TenNv = nhanVienBUS.selectByID(pn.getMaNV()).getHoten();
            DecimalFormat decimalFormat = new DecimalFormat("#,### đ"); // Khởi tạo một đối tượng DecimalFormat
            Object[] rowData = {
                i++,
                pn.getMaphieunhap(),
                TenNcc,
                TenNv,
                pn.getThoigiantao(),
                decimalFormat.format(pn.getTongTien())
            };
            tblModel.addRow(rowData); // Thêm hàng mới vào bảng
        }
        // Tạo renderer để căn giữa nội dung ở giữa ô
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);

        // Áp dụng renderer cho từng cột trong bảng
        for (int j = 0; j < tblModel.getColumnCount(); j++) {
            tblPhieuNhap.getColumnModel().getColumn(j).setCellRenderer(centerRenderer);
        }
    }
    
    public void setDefaultValue(){
        txtTimKiem.setText("");
        comboboxNCC.setSelectedIndex(0);
        cbxNhanVien.setSelectedIndex(0);
        datengaybatdau.setDate(null);
        datengayketthuc.setDate(null);
        txtminprice.setText("");
        txtmaxprice.setText("");
        arr = phieuNhapBUS.getAllPhieuNhap();
    }
    private PhieuNhapDTO selectPhieuNhap() {
        int selectedRow = tblPhieuNhap.getSelectedRow();
        PhieuNhapDTO result = null;
        if (selectedRow != -1) {
            //int mapnColumnIndex = taoPhieuNhap.getColumnIndexByName("Mã xuất phiếu", tblPhieuNhap); // Sử dụng đối tượng taoPhieuNhap để gọi phương thức getColumnIndexByName
            int mapn = (int) tblPhieuNhap.getValueAt(selectedRow, 1);
            phieuNhapBUS = new PhieuNhapBUS();
            result = phieuNhapBUS.selectByID(mapn);
        }
        return result;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnChiTietPN) {
            if (selectPhieuNhap() != null) {
                chiTietPhieuNhap = new ChiTietPhieuNhap(selectPhieuNhap());
                chiTietPhieuNhap.setLocationRelativeTo(null);
                chiTietPhieuNhap.setVisible(true);
            } else {
                JOptionPane.showMessageDialog(null, "Vui lòng chọn phiếu nhập");
            }
        }
    }

    @Override
    public void itemStateChanged(ItemEvent e) {
//        if (e.getSource() == comboboxNCC || e.getSource() == cbxNhanVien) {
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
        String ncc = comboboxNCC.getSelectedItem() != null ? comboboxNCC.getSelectedItem().toString() : "";
        String selectedNv = cbxNhanVien.getSelectedItem() != null ? cbxNhanVien.getSelectedItem().toString() : "";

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
        arr = phieuNhapBUS.findAllPhieuNhap(ncc, selectedNv, dateBD, dateKT, arrPrice);
        loadDataTalbe(arr);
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
            loadDataTalbe(arr);  // Hiển thị tất cả dữ liệu nếu không có từ khóa
        } else {
            // Lọc dữ liệu theo mã phiếu nhập (số) và tên nhà cung cấp (lấy từ mã nhà cung cấp)
            ArrayList<PhieuNhapDTO> filteredList = (ArrayList<PhieuNhapDTO>) arr.stream()
                    .filter(item -> {
                        boolean isMatch = false;

                        // Lọc theo mã phiếu nhập (số)
                        if (CheckPrice.isNumeric(keyword)) {
                            long maPhieuNhap = Long.parseLong(keyword);
                            if (item.getMaphieunhap() == maPhieuNhap) {
                                isMatch = true;
                            }
                        }

                        // Lọc theo tên nhà cung cấp (dựa trên mã nhà cung cấp)
                        int maNCC = item.getManhacungcap();
                        String tenNCC = nhaCungCapBUS.selectByID(maNCC).getTenncc();
                        if (tenNCC != null && tenNCC.toLowerCase().contains(keyword)) {
                            isMatch = true;
                        }

                        return isMatch;
                    })
                    .collect(Collectors.toList());

            loadDataTalbe(filteredList);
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
    private javax.swing.JButton btnChiTietPN;
    private javax.swing.JButton btnHuyPhieu;
    private javax.swing.JButton btnLamMoi;
    private javax.swing.JButton btnThemPN;
    private javax.swing.JButton btnTimKiem;
    private javax.swing.JButton btnXuatExcelPN;
    private javax.swing.JComboBox<String> cbxNhanVien;
    public javax.swing.JComboBox<String> comboboxNCC;
    public com.toedter.calendar.JDateChooser datengaybatdau;
    public com.toedter.calendar.JDateChooser datengayketthuc;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JPanel mainContentPN;
    private javax.swing.JPanel pnlBottom;
    private javax.swing.JPanel pnlLoc;
    private javax.swing.JPanel pnlTop;
    private javax.swing.JScrollPane scpnlshow;
    public javax.swing.JTable tblPhieuNhap;
    private javax.swing.JTextField txtTimKiem;
    public javax.swing.JTextField txtmaxprice;
    public javax.swing.JTextField txtminprice;
    private javax.swing.JLabel txtnhacungcap;
    private javax.swing.JLabel txtnhacungcap1;
    private javax.swing.JLabel txtnhacungcap2;
    private javax.swing.JLabel txtnhacungcap3;
    private javax.swing.JLabel txtnhacungcap4;
    private javax.swing.JLabel txtnhacungcap5;
    // End of variables declaration//GEN-END:variables

}
