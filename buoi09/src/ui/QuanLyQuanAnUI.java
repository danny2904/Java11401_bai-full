package ui;

import model.Ban;
import model.DongMon;
import model.KhachHang;
import model.KhachThuong;
import model.KhachVIP;
import model.DoAn;
import model.DoUong;
import model.Mon;
import model.PhieuGoiMon;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableModel;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeCellRenderer;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;

/**
 * Buổi 9 — cửa sổ chính QuanLyQuanAnUI ghép đủ: JTree thực đơn / bàn bên trái,
 * JTable món và JTable phiếu bên phải, form thêm món, hộp thoại JOptionPane,
 * JSplitPane chia khung và JFileChooser chọn tệp.
 *
 * Bài tập 1: xacNhanXoa(String doiTuong) dùng showConfirmDialog YES_NO_OPTION, gắn vào
 *            nút Xoá và nút Thoát; showMessageDialog "Da xoa mon M03"; nút Tìm showInputDialog.
 * Bài tập 2: JSplitPane ngang (cây | phải), phải chia dọc bằng JSplitPane (tableMon trên,
 *            form dưới), dividerLocation 300, oneTouchExpandable, resizeWeight 0.7.
 * Bài tập 3: dtmMon 4 cột Ma, Ten, Loai, Gia nạp 12 món bằng napBangThucDon gọi m.tinhGia();
 *            dtmPhieu 4 cột Mon, So luong, Don gia, Thanh tien; bấm dòng tableMon thì đổ
 *            mã, tên, giá lên form; nút Xoá kiểm tra dòng đang chọn rồi hỏi xacNhanXoa.
 * Bài tập 4: cayThucDon gốc "Quan an" → nMon (nDoAn, nDoUong) / nBan (nTrong, nSan),
 *            mỗi nút lá giữ cả đối tượng Mon / Ban; TreeSelectionListener lọc dtmMon khi
 *            bấm nút nhóm (getLevel() == 2).
 * Bài tập 5: ghép cây + bảng + form, nút Chon tep mở JFileChooser lọc *.dat.
 *
 * Chạy: javac --release 21 -d out src/model/*.java src/ui/*.java src/test/*.java
 *       java -cp out test.TestQuanLyQuanAnUI
 */
public class QuanLyQuanAnUI extends JFrame {

    // --- thanh menu (giữ từ buổi 8)
    private JMenuBar thanhMenu = new JMenuBar();
    private JMenu thucDonMenu = new JMenu("Thuc don");
    private JMenu banMenu = new JMenu("Ban");
    private JMenu phieuMenu = new JMenu("Phieu");
    private JMenu baoCaoMenu = new JMenu("Bao cao");
    private JMenuItem miThemMon = new JMenuItem("Them mon");
    private JMenuItem miXoaMon = new JMenuItem("Xoa mon");
    private JMenuItem miTimMon = new JMenuItem("Tim mon");
    private JMenuItem miXemBan = new JMenuItem("Xem ban");
    private JMenuItem miXemPhieu = new JMenuItem("Xem phieu");
    private JMenuItem miThanhToan = new JMenuItem("Thanh toan");
    private JMenuItem miDoanhThu = new JMenuItem("Doanh thu");

    // --- popup menu cho bảng phiếu (giữ từ buổi 8, buổi 9 gắn vào tablePhieu)
    private JPopupMenu popupPhieu = new JPopupMenu();
    private JMenuItem miPopupThemDong = new JMenuItem("Them dong mon");
    private JMenuItem miPopupBotDong = new JMenuItem("Bot dong dang chon");
    private JMenuItem miPopupGhiChu = new JMenuItem("Ghi chu cho mon");
    private JMenuItem miPopupXoaDong = new JMenuItem("Xoa dong");

    // --- Bài tập 2: hai thanh chia
    private JSplitPane splitNgang;
    private JSplitPane splitPhai;

    // --- Bài tập 4: cây thực đơn và bàn
    private DefaultMutableTreeNode goc;
    private DefaultMutableTreeNode nMon, nDoAn, nDoUong;
    private DefaultMutableTreeNode nBan, nTrong, nSan;
    private JTree treeThucDon;

    // --- Bài tập 3: hai bảng
    private DefaultTableModel dtmMon;
    private JTable tableMon;
    private DefaultTableModel dtmPhieu;
    private JTable tablePhieu;

    // --- form thêm món
    private JPanel panelForm = new JPanel(new BorderLayout(6, 4));
    private JTextField txtMa = new JTextField(6);
    private JTextField txtTen = new JTextField(14);
    private JTextField txtGia = new JTextField(7);
    private JRadioButton rdoDoAn = new JRadioButton("Do an");
    private JRadioButton rdoDoUong = new JRadioButton("Do uong", true);
    private ButtonGroup nhomLoai = new ButtonGroup();
    private JComboBox<String> cboSize = new JComboBox<>(new String[]{"S", "M", "L"});
    private JCheckBox chkConBan = new JCheckBox("Con ban", true);
    private JSlider sliderGiam = new JSlider(0, 50, 0);

    // --- thanh nút ở đáy
    private JPanel panelNut = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 4));
    private JButton btnThem = new JButton("Them mon");
    private JButton btnXoa = new JButton("Xoa mon");
    private JButton btnTim = new JButton("Tim mon");
    private JButton btnThoat = new JButton("Thoat");
    private JButton btnChonTep = new JButton("Chon tep");
    private JLabel lblTrangThai = new JLabel("San sang");

    // --- dữ liệu
    private ArrayList<Mon> dsMon = new ArrayList<Mon>();
    private HashMap<String, Mon> monTheoMa = new HashMap<String, Mon>();
    private ArrayList<KhachHang> dsKhach = new ArrayList<KhachHang>();
    private ArrayList<Ban> dsBan = new ArrayList<Ban>();
    private ArrayList<PhieuGoiMon> dsPhieu = new ArrayList<PhieuGoiMon>();
    private PhieuGoiMon phieuDangMo;

    /** Hai danh sách song song với hai cột đầu của tableMon: dòng thứ i ứng với phần tử thứ i. */
    private ArrayList<Mon> dsMonDangXem = new ArrayList<Mon>();
    private ArrayList<Ban> dsBanDangXem = new ArrayList<Ban>();
    private boolean dangXemBan = false;
    /** Đang đổ dữ liệu lên form thì các listener của ô chọn không được ghi đè lblTrangThai. */
    private boolean dangDoDuLieu = false;

    public QuanLyQuanAnUI(String title) {
        super(title);
        addControls();
        addEvents();
        fakeData();
    }

    public void showWindow() {
        setSize(1240, 720);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    // ------------------------------------------------------------------ giao diện
    private void addControls() {
        setLayout(new BorderLayout(6, 6));

        // thanh menu (bài tập 4 buổi 8)
        thucDonMenu.add(miThemMon);
        thucDonMenu.add(miXoaMon);
        thucDonMenu.add(miTimMon);
        banMenu.add(miXemBan);
        phieuMenu.add(miXemPhieu);
        phieuMenu.add(miThanhToan);
        baoCaoMenu.add(miDoanhThu);
        thanhMenu.add(thucDonMenu);
        thanhMenu.add(banMenu);
        thanhMenu.add(phieuMenu);
        thanhMenu.add(baoCaoMenu);
        setJMenuBar(thanhMenu);

        // bên trái: cayThucDon trong JScrollPane
        goc = new DefaultMutableTreeNode("Quan an");
        treeThucDon = new JTree(goc);
        treeThucDon.setRowHeight(24);
        treeThucDon.setFont(new Font("DejaVu Sans", Font.PLAIN, 13));
        treeThucDon.setCellRenderer(new CayRenderer());

        JPanel pnLeft = new JPanel(new BorderLayout());
        pnLeft.setPreferredSize(new Dimension(300, 0));
        pnLeft.add(new JLabel("  Thuc don & ban"), BorderLayout.NORTH);
        pnLeft.add(new JScrollPane(treeThucDon), BorderLayout.CENTER);

        // bên phải trên: tableMon (dtmMon bốn cột Ma, Ten, Loai, Gia)
        dtmMon = new DefaultTableModel(new String[]{"Ma", "Ten", "Loai", "Gia"}, 0);
        tableMon = new JTable(dtmMon);
        tableMon.setRowHeight(26);
        tableMon.setFont(new Font("DejaVu Sans", Font.PLAIN, 13));

        // bên phải dưới: panelForm + tablePhieu (dtmPhieu bốn cột Mon, So luong, Don gia, Thanh tien)
        dtmPhieu = new DefaultTableModel(new String[]{"Mon", "So luong", "Don gia", "Thanh tien"}, 0);
        tablePhieu = new JTable(dtmPhieu);
        tablePhieu.setRowHeight(24);
        tablePhieu.setFont(new Font("DejaVu Sans", Font.PLAIN, 13));
        popupPhieu.add(miPopupThemDong);
        popupPhieu.add(miPopupBotDong);
        popupPhieu.add(miPopupGhiChu);
        popupPhieu.add(miPopupXoaDong);
        tablePhieu.setComponentPopupMenu(popupPhieu);

        JPanel panelO = new JPanel(new GridLayout(3, 2, 4, 4));
        panelO.add(new JLabel("Ma mon:"));
        panelO.add(txtMa);
        panelO.add(new JLabel("Ten mon:"));
        panelO.add(txtTen);
        panelO.add(new JLabel("Gia goc:"));
        panelO.add(txtGia);

        nhomLoai.add(rdoDoAn);
        nhomLoai.add(rdoDoUong);
        sliderGiam.setPreferredSize(new Dimension(120, 32));
        sliderGiam.setMajorTickSpacing(10);
        sliderGiam.setPaintTicks(true);
        JPanel panelChon = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 2));
        panelChon.add(rdoDoAn);
        panelChon.add(rdoDoUong);
        panelChon.add(cboSize);
        panelChon.add(chkConBan);
        panelChon.add(new JLabel("Giam %:"));
        panelChon.add(sliderGiam);
        panelChon.add(btnThem);

        panelForm.add(panelO, BorderLayout.WEST);
        panelForm.add(panelChon, BorderLayout.CENTER);
        panelForm.setBorder(new EmptyBorder(4, 4, 4, 4));

        JPanel panelDuoi = new JPanel(new BorderLayout(6, 4));
        panelDuoi.add(panelForm, BorderLayout.NORTH);
        panelDuoi.add(new JScrollPane(tablePhieu), BorderLayout.CENTER);

        // Bài tập 2: chia dọc bên phải — tableMon ở trên, panelForm (kèm bảng phiếu) ở dưới
        splitPhai = new JSplitPane(JSplitPane.VERTICAL_SPLIT,
                new JScrollPane(tableMon), panelDuoi);
        splitPhai.setResizeWeight(0.7);
        splitPhai.setDividerLocation(380);
        splitPhai.setOneTouchExpandable(true);

        // Bài tập 2: chia ngang — cây bên trái rộng 300 pixel, phần phải ở bên phải
        splitNgang = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, pnLeft, splitPhai);
        splitNgang.setDividerLocation(300);
        splitNgang.setOneTouchExpandable(true);

        add(splitNgang, BorderLayout.CENTER);

        panelNut.add(btnThem);
        panelNut.add(btnXoa);
        panelNut.add(btnTim);
        panelNut.add(btnThoat);
        panelNut.add(btnChonTep);
        panelNut.add(Box.createHorizontalStrut(12));
        panelNut.add(lblTrangThai);
        add(panelNut, BorderLayout.SOUTH);
    }

    /** Nút cây hiện "ma - ten" cho nút lá là Mon, "ma ban - suc chua" cho nút lá là Ban. */
    private static class CayRenderer extends DefaultTreeCellRenderer {
        @Override
        public Component getTreeCellRendererComponent(JTree tree, Object value, boolean sel,
                boolean expanded, boolean leaf, int row, boolean hasFocus) {
            super.getTreeCellRendererComponent(tree, value, sel, expanded, leaf, row, hasFocus);
            if (value instanceof DefaultMutableTreeNode) {
                Object uo = ((DefaultMutableTreeNode) value).getUserObject();
                if (uo instanceof Mon) {
                    Mon m = (Mon) uo;
                    setText(m.getMa() + " - " + m.getTen());
                } else if (uo instanceof Ban) {
                    Ban b = (Ban) uo;
                    setText(b.getMaBan() + " - " + b.getSucChua() + " cho");
                }
            }
            return this;
        }
    }

    // ------------------------------------------------------------------ sự kiện
    private void addEvents() {
        // Bài tập 4: bấm nhóm trên cây (getLevel() == 2) thì lọc lại tableMon
        treeThucDon.addTreeSelectionListener(e -> xuLyChonCay());

        // Bài tập 3: bấm dòng trong tableMon thì đổ mã, tên, giá lên form
        tableMon.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                doDuLieuLenForm();
            }
        });

        // nút trên thanh nút — một ActionListener dùng chung, đọc e.getSource()
        ActionListener nutChung = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Object nguon = e.getSource();
                if (nguon == btnThem) {
                    lblTrangThai.setText("Ban vua bam: Them");
                    themMon();
                } else if (nguon == btnXoa) {
                    lblTrangThai.setText("Ban vua bam: Xoa");
                    xoaMon();
                } else if (nguon == btnTim) {
                    lblTrangThai.setText("Ban vua bam: Tim");
                    timMon();
                } else if (nguon == btnThoat) {
                    thoat();
                } else if (nguon == btnChonTep) {
                    chonTep();
                }
            }
        };
        btnThem.addActionListener(nutChung);
        btnXoa.addActionListener(nutChung);
        btnTim.addActionListener(nutChung);
        btnThoat.addActionListener(nutChung);
        btnChonTep.addActionListener(nutChung);

        // ô chọn trong form — giữ ItemListener từ buổi 8
        cboSize.addItemListener(e -> {
            if (!dangDoDuLieu && e.getStateChange() == ItemEvent.SELECTED)
                lblTrangThai.setText("Size: " + cboSize.getSelectedItem());
        });
        chkConBan.addItemListener(e -> {
            if (!dangDoDuLieu)
                lblTrangThai.setText(e.getStateChange() == ItemEvent.SELECTED ? "Con ban" : "Ngung ban");
        });
        txtMa.addActionListener(e -> {
            if (!dangDoDuLieu) traTheoTxtMa();
        });

        // menu
        miThemMon.addActionListener(e -> {
            lblTrangThai.setText("Menu: Them mon");
            themMon();
        });
        miXoaMon.addActionListener(e -> {
            lblTrangThai.setText("Menu: Xoa mon");
            xoaMon();
        });
        miTimMon.addActionListener(e -> {
            lblTrangThai.setText("Menu: Tim mon");
            timMon();
        });
        miXemBan.addActionListener(e -> {
            napBangBan(null);
            lblTrangThai.setText("Menu: Xem ban (" + dsBan.size() + " ban)");
        });
        miXemPhieu.addActionListener(e -> {
            napBangPhieu(phieuDangMo);
            lblTrangThai.setText("Menu: Xem phieu " + phieuDangMo.getMa());
        });
        miThanhToan.addActionListener(e -> thongBaoThanhToan());
        miDoanhThu.addActionListener(e -> lblTrangThai.setText("Doanh thu tam tinh: " + tienCaQuan()));

        // popup trên tablePhieu
        miPopupThemDong.addActionListener(e -> popupThemDongMon());
        miPopupBotDong.addActionListener(e -> popupBotDongDangChon());
        miPopupGhiChu.addActionListener(e -> popupGhiChuChoMon());
        miPopupXoaDong.addActionListener(e -> popupXoaDong());
    }

    // ------------------------------------------------------------------ Bài tập 1: hộp thoại
    /** Hỏi xác nhận trước khi xoá — YES mới trả về true. */
    private boolean xacNhanXoa(String doiTuong) {
        int kq = JOptionPane.showConfirmDialog(this,
                "Ban muon xoa " + doiTuong + "?",
                "Xac nhan xoa", JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);
        return kq == JOptionPane.YES_OPTION;
    }

    private void thoat() {
        if (xacNhanXoa("thoat khoi ung dung")) {
            System.exit(0);
        }
    }

    /** Nút Tim: showInputDialog hỏi mã món; bấm Cancel hoặc X trả về null nên phải kiểm tra. */
    private void timMon() {
        String ma = (String) JOptionPane.showInputDialog(this,
                "Nhap ma mon can tim:", "Tim mon",
                JOptionPane.QUESTION_MESSAGE);
        if (ma == null) {
            return;                       // nguoi dung bam Cancel hoac dong hop thoai
        }
        ma = ma.trim();
        if (ma.isEmpty()) {
            lblTrangThai.setText("Ma khong duoc rong");
            return;
        }
        Mon m = monTheoMa.get(ma);
        lblTrangThai.setText(m != null ? m.toString() : "Khong co mon " + ma);
    }

    // ------------------------------------------------------------------ Bài tập 4: cây
    /** Dựng lại cây từ dsMon và dsBan; nút lá giữ CẢ đối tượng Mon / Ban. */
    private void dungCay() {
        goc.removeAllChildren();
        nMon = new DefaultMutableTreeNode("Mon");
        nDoAn = new DefaultMutableTreeNode("Do an");
        nDoUong = new DefaultMutableTreeNode("Do uong");
        for (Mon m : dsMon) {
            DefaultMutableTreeNode nut = new DefaultMutableTreeNode(m);
            if (m instanceof DoUong)
                nDoUong.add(nut);
            else
                nDoAn.add(nut);
        }
        nMon.add(nDoAn);
        nMon.add(nDoUong);

        nBan = new DefaultMutableTreeNode("Ban");
        nTrong = new DefaultMutableTreeNode("Trong nha");
        nSan = new DefaultMutableTreeNode("San vuon");
        for (Ban b : dsBan) {
            DefaultMutableTreeNode nut = new DefaultMutableTreeNode(b);
            if ("san vuon".equals(b.getKhuVuc()))
                nSan.add(nut);
            else
                nTrong.add(nut);
        }
        nBan.add(nTrong);
        nBan.add(nSan);

        goc.add(nMon);
        goc.add(nBan);

        for (int i = 0; i < treeThucDon.getRowCount(); i++) {
            treeThucDon.expandRow(i);       // mở sẵn khi chạy
        }
    }

    /**
     * Nút gốc (getLevel() 0) và hai nhánh Mon, Ban (getLevel() 1): KHÔNG đổi bảng.
     * Bốn nút nhóm (getLevel() == 2): lọc bảng theo nhóm. Nút lá (getLevel() == 3):
     * lọc nhóm của nó rồi chọn luôn dòng tương ứng trong bảng.
     */
    private void xuLyChonCay() {
        Object vat = treeThucDon.getLastSelectedPathComponent();
        if (!(vat instanceof DefaultMutableTreeNode)) {
            return;
        }
        DefaultMutableTreeNode nut = (DefaultMutableTreeNode) vat;
        Object uo = nut.getUserObject();
        String ten = nut.toString();

        if (nut.getLevel() == 2) {
            if (ten.equals("Do an") || ten.equals("Do uong")) {
                napBangTheoNhom(ten);
            } else if (ten.equals("Trong nha")) {
                napBangBan("trong nha");
            } else if (ten.equals("San vuon")) {
                napBangBan("san vuon");
            }
        } else if (nut.getLevel() == 3 && uo instanceof Mon) {
            Mon m = (Mon) uo;
            napBangTheoNhom(nhomCua(m));
            chonDongTheoMa(m.getMa());
        } else if (nut.getLevel() == 3 && uo instanceof Ban) {
            Ban b = (Ban) uo;
            napBangBan(b.getKhuVuc());
            chonDongTheoMa(b.getMaBan());
        }
    }

    /** Nhóm của món lấy theo lớp thực (đa hình): Do uong hay Do an. */
    private static String nhomCua(Mon m) {
        return m instanceof DoUong ? "Do uong" : "Do an";
    }

    /** Size chỉ có ở DoUong; DoAn trả "-". */
    private static String sizeCua(Mon m) {
        return m instanceof DoUong ? ((DoUong) m).getSize() : "-";
    }

    // ------------------------------------------------------------------ Bài tập 3: hai bảng
    /** Nạp lại toàn bộ 12 món của dsMon vào dtmMon — cột Gia gọi m.tinhGia(). */
    private void napBangThucDon() {
        napBangTheoNhom(null);
    }

    /** Nạp dtmMon bốn cột Ma, Ten, Loai, Gia; nhom == null là cả 12 món. */
    private void napBangTheoNhom(String nhom) {
        dtmMon.setDataVector(new Object[0][], new String[]{"Ma", "Ten", "Loai", "Gia"});
        dsMonDangXem.clear();
        dangXemBan = false;
        for (Mon m : dsMon) {
            if (nhom != null && !nhomCua(m).equals(nhom)) {
                continue;
            }
            dsMonDangXem.add(m);
            dtmMon.addRow(new Object[]{m.getMa(), m.getTen(), nhomCua(m),
                    Mon.TIEN.format(m.tinhGia())});
        }
    }

    /** Bấm nhóm Trong nha / San vuon: tableMon hiện các bàn theo khu vực. */
    private void napBangBan(String khuVuc) {
        dtmMon.setDataVector(new Object[0][], new String[]{"Ma ban", "Khu vuc", "Suc chua", "Dang phuc vu"});
        dsBanDangXem.clear();
        dangXemBan = true;
        for (Ban b : dsBan) {
            if (khuVuc != null && !b.getKhuVuc().equals(khuVuc)) {
                continue;
            }
            dsBanDangXem.add(b);
            dtmMon.addRow(new Object[]{b.getMaBan(), b.getKhuVuc(), b.getSucChua() + " cho",
                    b.isDangPhucVu() ? "dang phuc vu" : "trong"});
        }
    }

    /** Nạp dtmPhieu từ danh sách DongMon của một phiếu. */
    private void napBangPhieu(PhieuGoiMon p) {
        dtmPhieu.setRowCount(0);
        if (p == null) {
            return;
        }
        for (DongMon d : p.getDong()) {
            dtmPhieu.addRow(new Object[]{d.getTenMon(), d.getSoLuong(),
                    Mon.TIEN.format(d.getDonGia()), Mon.TIEN.format(d.getThanhTien())});
        }
    }

    /** Chọn dòng i của tableMon; i chưa chọn thì getSelectedRow() trả -1. */
    private void chonDongTheoMa(String ma) {
        for (int dong = 0; dong < dtmMon.getRowCount(); dong++) {
            if (ma.equals(dtmMon.getValueAt(dong, 0))) {
                tableMon.setRowSelectionInterval(dong, dong);
                return;
            }
        }
    }

    /** Bấm dòng tableMon: đổ mã, tên, giá (và các ô chọn) lên panelForm. */
    private void doDuLieuLenForm() {
        int dong = tableMon.getSelectedRow();
        if (dong < 0) {
            return;
        }
        if (dangXemBan) {
            if (dong < dsBanDangXem.size()) {
                lblTrangThai.setText("Ban: " + dsBanDangXem.get(dong).toString());
            }
            return;
        }
        if (dong >= dsMonDangXem.size()) {
            return;
        }
        Mon m = dsMonDangXem.get(dong);
        dangDoDuLieu = true;
        try {
            txtMa.setText(m.getMa());
            txtTen.setText(m.getTen());
            txtGia.setText(String.valueOf(m.getGiaGoc()));
            rdoDoAn.setSelected(!(m instanceof DoUong));
            rdoDoUong.setSelected(m instanceof DoUong);
            cboSize.setSelectedItem(m instanceof DoUong ? ((DoUong) m).getSize() : "M");
            chkConBan.setSelected(m.isConBan());
            sliderGiam.setValue(0);
        } finally {
            dangDoDuLieu = false;
        }
        lblTrangThai.setText("Chon dong: " + m.getMa() + " - " + m.getTen());
    }

    // ------------------------------------------------------------------ xử lý nút
    private void themMon() {
        String ma = txtMa.getText().trim();
        String ten = txtTen.getText().trim();
        String giaNhap = txtGia.getText().trim();

        if (ma.isEmpty() || ten.isEmpty()) {
            lblTrangThai.setText("Ma va ten mon khong duoc rong");
            return;
        }
        if (monTheoMa.containsKey(ma)) {
            lblTrangThai.setText("Ma mon da ton tai: " + ma);
            return;
        }
        double gia;
        try {
            gia = Double.parseDouble(giaNhap);
        } catch (NumberFormatException ex) {
            lblTrangThai.setText("Gia phai la so");
            return;
        }
        if (gia <= 0) {
            lblTrangThai.setText("Gia phai lon hon 0");
            return;
        }
        String size = (String) cboSize.getSelectedItem();
        Mon m;
        if (rdoDoUong.isSelected()) {
            m = new DoUong(ma, ten, gia, size);
        } else {
            m = new DoAn(ma, ten, gia);
        }
        m.setConBan(chkConBan.isSelected());
        if (m.getMa() == null || m.getTen() == null || m.getGiaGoc() == 0) {
            lblTrangThai.setText("Du lieu khong hop le");
            return;
        }
        dsMon.add(m);
        monTheoMa.put(m.getMa(), m);
        dungCay();
        napBangThucDon();
        lblTrangThai.setText("Da them mon " + m.getMa() + " - " + dsMon.size() + " mon");
    }

    /**
     * Nút Xoá: chưa chọn dòng nào thì báo "Chua chon mon nao"; chọn rồi thì hỏi
     * xacNhanXoa trước khi dtmMon.removeRow(row), xong báo "Da xoa mon <ma>".
     */
    private void xoaMon() {
        int dong = tableMon.getSelectedRow();
        if (dong < 0 || dangXemBan) {
            lblTrangThai.setText("Chua chon mon nao");
            return;
        }
        String ma = (String) dtmMon.getValueAt(dong, 0);
        if (!xacNhanXoa("mon " + ma)) {
            lblTrangThai.setText("Khong xoa mon " + ma);
            return;
        }
        dtmMon.removeRow(dong);
        Mon m = dsMonDangXem.remove(dong);
        dsMon.remove(m);
        monTheoMa.remove(m.getMa());
        dungCay();
        napBangPhieu(phieuDangMo);
        JOptionPane.showMessageDialog(this, "Da xoa mon " + ma,
                "Xoa mon", JOptionPane.INFORMATION_MESSAGE);
        lblTrangThai.setText("Da xoa mon " + ma);
    }

    /** Nhấn Enter trong txtMa: rỗng thì báo, có mã thì tra monTheoMa. */
    private void traTheoTxtMa() {
        String ma = txtMa.getText().trim();
        if (ma.isEmpty()) {
            lblTrangThai.setText("Ma khong duoc rong");
            return;
        }
        Mon m = monTheoMa.get(ma);
        lblTrangThai.setText(m != null ? m.toString() : "Khong co mon " + ma);
    }

    // ------------------------------------------------------------------ popup trên bảng phiếu
    private void popupThemDongMon() {
        Mon m = monTheoMa.get(txtMa.getText().trim());
        if (m == null) {
            lblTrangThai.setText("Popup: Khong co mon ");
            return;
        }
        if (!m.isConBan()) {
            lblTrangThai.setText("Popup: Mon " + m.getMa() + " da ngung ban");
            return;
        }
        phieuDangMo.themDong(new DongMon(m.getMa(), m.getTen(), 1, m.tinhGia(), ""));
        napBangPhieu(phieuDangMo);
        lblTrangThai.setText("Popup: Da them dong mon " + m.getTen());
    }

    private void popupBotDongDangChon() {
        int dong = tablePhieu.getSelectedRow();
        if (dong < 0) {
            lblTrangThai.setText("Popup: Chua chon dong nao trong bang phieu");
            return;
        }
        DongMon d = phieuDangMo.getDong().remove(dong);
        napBangPhieu(phieuDangMo);
        lblTrangThai.setText("Popup: Da bot dong dang chon (" + d.getTenMon() + ")");
    }

    private void popupGhiChuChoMon() {
        int dong = tablePhieu.getSelectedRow();
        if (dong < 0) {
            lblTrangThai.setText("Popup: Chua chon dong nao trong bang phieu");
            return;
        }
        DongMon d = phieuDangMo.getDong().get(dong);
        String ghiChu = (String) JOptionPane.showInputDialog(this,
                "Ghi chu cho mon " + d.getTenMon() + ":", "Ghi chu",
                JOptionPane.QUESTION_MESSAGE, null, null, d.getGhiChu());
        if (ghiChu == null) {
            return;
        }
        d.setGhiChu(ghiChu.trim());
        napBangPhieu(phieuDangMo);
        lblTrangThai.setText("Popup: Da ghi chu cho mon " + d.getTenMon());
    }

    private void popupXoaDong() {
        int dong = tablePhieu.getSelectedRow();
        if (dong < 0) {
            lblTrangThai.setText("Popup: Chua chon dong nao trong bang phieu");
            return;
        }
        DongMon d = phieuDangMo.getDong().get(dong);
        if (!xacNhanXoa("dong " + d.getTenMon())) {
            return;
        }
        phieuDangMo.getDong().remove(dong);
        napBangPhieu(phieuDangMo);
        lblTrangThai.setText("Popup: Da xoa dong " + d.getTenMon());
    }

    // ------------------------------------------------------------------ Bài tập 5: chọn tệp
    /** Nút Chon tep: showSaveDialog, lọc *.dat, in tên tệp ra lblTrangThai. */
    private void chonTep() {
        JFileChooser chonTep = new JFileChooser(".");
        chonTep.setDialogTitle("Chon tep luu du lieu");
        chonTep.setFileFilter(new FileNameExtensionFilter("Tep du lieu (*.dat)", "dat"));
        int kq = chonTep.showSaveDialog(this);
        if (kq == JFileChooser.APPROVE_OPTION) {          // Cancel -> CANCEL_OPTION, khong goi getSelectedFile
            File tep = chonTep.getSelectedFile();
            lblTrangThai.setText("Tep da chon: " + tep.getName());
        }
    }

    private void thongBaoThanhToan() {
        PhieuGoiMon p = phieuDangMo;
        String msg = "Phieu " + p.getMa() + " - ban " + p.tenBan() + "\n"
                + "Khach " + p.getKhach().getTen() + " (" + p.getKhach().loaiKhach() + "): giam "
                + Math.round(p.getKhach().giamGia() * 100) + "%\n"
                + "Tam tinh: " + Mon.TIEN.format(p.tinhTienPhieu()) + " d\n"
                + "Phai tra: " + Mon.TIEN.format(p.tinhTienSauGiam()) + " d";
        JOptionPane.showMessageDialog(this, msg, "Thanh toan phieu " + p.getMa(),
                JOptionPane.INFORMATION_MESSAGE);
    }

    private String tienCaQuan() {
        double tong = 0;
        for (PhieuGoiMon p : dsPhieu) {
            tong += p.tinhTienSauGiam();
        }
        return Mon.TIEN.format(tong) + " d (" + dsPhieu.size() + " phieu)";
    }

    // ------------------------------------------------------------------ dữ liệu mẫu
    private void fakeData() {
        // 12 món: 8 đồ ăn + 4 đồ uống
        themMonVaoDs("M01", "Pho bo", "Do an", "M", 45000);
        themMonVaoDs("M02", "Com rang duong chau", "Do an", "M", 55000);
        themMonVaoDs("M03", "Com chay cha bong", "Do an", "M", 60000);
        themMonVaoDs("M04", "Goi cuon tom thit", "Do an", "S", 30000);
        themMonVaoDs("M05", "Khoai tay chien", "Do an", "S", 25000);
        themMonVaoDs("M06", "Dui ga chien", "Do an", "M", 40000);
        themMonVaoDs("M07", "Bun cha Ha Noi", "Do an", "M", 50000);
        themMonVaoDs("M08", "Chao suon", "Do an", "S", 35000);
        themMonVaoDs("U01", "Phin sua da", "Do uong", "M", 25000);
        themMonVaoDs("U02", "Tra dao cam sa", "Do uong", "M", 30000);
        themMonVaoDs("U03", "Nuoc ep cam", "Do uong", "L", 35000);
        themMonVaoDs("U04", "Soda chanh", "Do uong", "S", 22000);
        dsMon.get(2).setConBan(false);      // M03 ngung ban

        // 3 khách
        dsKhach.add(new KhachThuong("K01", "An", "0900000001"));
        dsKhach.add(new KhachVIP("K02", "Binh", "0900000002", 60));
        dsKhach.add(new KhachVIP("K03", "Chi", "0900000003", 50));

        // 6 bàn: 4 trong nhà, 2 sân vườn
        dsBan.add(new Ban("B1", "trong nha", 2));
        dsBan.add(new Ban("B2", "trong nha", 4));
        dsBan.add(new Ban("B3", "trong nha", 4));
        dsBan.add(new Ban("B4", "trong nha", 6));
        dsBan.add(new Ban("B5", "san vuon", 4));
        dsBan.add(new Ban("B6", "san vuon", 6));
        dsBan.get(1).setDangPhucVu(true);

        // 2 phiếu: P01 bàn B1 khách thường An; P02 bàn B2 khách VIP Binh đang mở
        PhieuGoiMon p1 = new PhieuGoiMon("P01", dsBan.get(0), dsKhach.get(0));
        p1.themDong(dongMon("M01", 2, ""));
        p1.themDong(dongMon("U01", 1, "it da"));
        PhieuGoiMon p2 = new PhieuGoiMon("P02", dsBan.get(1), dsKhach.get(1));
        p2.themDong(dongMon("M02", 1, ""));
        p2.themDong(dongMon("M04", 1, ""));
        p2.themDong(dongMon("U02", 2, ""));
        dsPhieu.add(p1);
        dsPhieu.add(p2);
        phieuDangMo = p2;

        dungCay();
        napBangThucDon();
        napBangPhieu(phieuDangMo);
        lblTrangThai.setText(dsMon.size() + " mon - " + dsBan.size() + " ban - "
                + dsPhieu.size() + " phieu - phieu dang mo " + phieuDangMo.getMa()
                + ": " + Mon.TIEN.format(phieuDangMo.tinhTienSauGiam()) + " d");
    }

    private void themMonVaoDs(String ma, String ten, String loai, String size, double gia) {
        Mon m = "Do uong".equals(loai) ? new DoUong(ma, ten, gia, size) : new DoAn(ma, ten, gia);
        dsMon.add(m);
        monTheoMa.put(m.getMa(), m);
    }

    /** Dòng món chép đơn giá lúc gọi: donGia = m.tinhGia() của món trong thực đơn. */
    private DongMon dongMon(String maMon, int soLuong, String ghiChu) {
        Mon m = monTheoMa.get(maMon);
        return new DongMon(maMon, m.getTen(), soLuong, m.tinhGia(), ghiChu);
    }
}
