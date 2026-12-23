package ui;

import model.Ban;
import model.BaoCao;
import model.DoAn;
import model.DoUong;
import model.DongMon;
import model.KhachHang;
import model.KhachThuong;
import model.KhachVIP;
import model.KhoCSDL;
import model.Mon;
import model.PhieuGoiMon;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.JTree;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Buổi 9–10 — cửa sổ chính của ứng dụng quản lý món ăn.
 * Bên trái là cây thực đơn / bàn; bên phải là bảng thực đơn kèm form và thanh nút.
 * Hai nút Lưu CSDL / Đọc CSDL gọi KhoCSDL (JDBC SQLite) và bắt SQLException để ứng dụng
 * không sập khi thiếu jar sqlite-jdbc. Khuôn: constructor gọi addControls() → addEvents() → fakeData().
 */
public class QuanLyQuanAnUI extends JFrame {

    private final ArrayList<Mon> dsMon = new ArrayList<Mon>();
    private final ArrayList<Ban> dsBan = new ArrayList<Ban>();
    private final ArrayList<PhieuGoiMon> dsPhieu = new ArrayList<PhieuGoiMon>();

    /** Các món đang hiện trên bảng (có thể đã lọc theo nhánh cây). */
    private final ArrayList<Mon> dsHienThi = new ArrayList<Mon>();

    private DefaultTableModel dtmMon;
    private JTable tblMon;
    private JTree cayThucDon;
    private JTextField txtMa;
    private JTextField txtTen;
    private JTextField txtGia;
    private JComboBox<String> cboLoai;
    private JComboBox<String> cboSize;
    private JButton btnThem;
    private JButton btnXoa;
    private JButton btnLuuCSDL;
    private JButton btnDocCSDL;
    private JMenuItem miThem;
    private JMenuItem miXoa;
    private JMenuItem miLuuCSDL;
    private JMenuItem miDocCSDL;
    private JMenuItem miTopMon;
    private JMenuItem miThoat;
    private JLabel lblTrangThai;

    public QuanLyQuanAnUI(String title) {
        super(title);
        addControls();
        addEvents();
        fakeData();
    }

    public void showWindow() {
        setSize(1000, 640);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    // ------------------------------------------------------------------ giao diện
    private void addControls() {
        setJMenuBar(taoThanhMenu());

        DefaultMutableTreeNode goc = new DefaultMutableTreeNode("Quán ăn");
        DefaultMutableTreeNode nThucDon = new DefaultMutableTreeNode("Thực đơn");
        nThucDon.add(new DefaultMutableTreeNode("Đồ ăn"));
        nThucDon.add(new DefaultMutableTreeNode("Đồ uống"));
        DefaultMutableTreeNode nBan = new DefaultMutableTreeNode("Bàn");
        nBan.add(new DefaultMutableTreeNode("Trong nhà"));
        nBan.add(new DefaultMutableTreeNode("Sân vườn"));
        goc.add(nThucDon);
        goc.add(nBan);

        cayThucDon = new JTree(new DefaultTreeModel(goc));
        cayThucDon.setRowHeight(24);
        for (int i = 0; i < cayThucDon.getRowCount(); i++) {
            cayThucDon.expandRow(i);
        }

        dtmMon = new DefaultTableModel(new String[]{"Mã", "Tên món", "Loại", "Giá bán"}, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };
        tblMon = new JTable(dtmMon);
        tblMon.setRowHeight(26);

        txtMa = new JTextField(7);
        txtTen = new JTextField(14);
        txtGia = new JTextField(7);
        cboLoai = new JComboBox<String>(new String[]{KhoCSDL.LOAI_DO_AN, KhoCSDL.LOAI_DO_UONG});
        cboSize = new JComboBox<String>(new String[]{"S", "M", "L"});
        cboSize.setEnabled(false);

        btnThem = new JButton("Thêm món");
        btnXoa = new JButton("Xoá món");
        btnLuuCSDL = new JButton("Lưu CSDL");
        btnDocCSDL = new JButton("Đọc CSDL");

        JPanel pnForm = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        pnForm.add(new JLabel("Mã"));
        pnForm.add(txtMa);
        pnForm.add(new JLabel("Tên"));
        pnForm.add(txtTen);
        pnForm.add(new JLabel("Giá"));
        pnForm.add(txtGia);
        pnForm.add(new JLabel("Loại"));
        pnForm.add(cboLoai);
        pnForm.add(new JLabel("Size"));
        pnForm.add(cboSize);

        JPanel pnNut = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        pnNut.add(btnThem);
        pnNut.add(btnXoa);
        pnNut.add(btnLuuCSDL);
        pnNut.add(btnDocCSDL);

        JPanel pnPhai = new JPanel(new BorderLayout());
        pnPhai.add(new JScrollPane(tblMon), BorderLayout.CENTER);

        JPanel pnDuoi = new JPanel(new GridLayout(2, 1));
        pnDuoi.add(pnForm);
        pnDuoi.add(pnNut);
        pnPhai.add(pnDuoi, BorderLayout.SOUTH);

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT,
                new JScrollPane(cayThucDon), pnPhai);
        split.setDividerLocation(230);
        split.setOneTouchExpandable(true);

        lblTrangThai = new JLabel("  Sẵn sàng");
        lblTrangThai.setBorder(new EmptyBorder(6, 6, 6, 6));

        JPanel root = new JPanel(new BorderLayout());
        root.add(split, BorderLayout.CENTER);
        root.add(lblTrangThai, BorderLayout.SOUTH);
        setContentPane(root);
    }

    private JMenuBar taoThanhMenu() {
        JMenuBar bar = new JMenuBar();

        JMenu mThucDon = new JMenu("Thực đơn");
        miThem = new JMenuItem("Thêm món");
        miXoa = new JMenuItem("Xoá món");
        miLuuCSDL = new JMenuItem("Lưu CSDL");
        miDocCSDL = new JMenuItem("Đọc CSDL");
        miThoat = new JMenuItem("Thoát");
        mThucDon.add(miThem);
        mThucDon.add(miXoa);
        mThucDon.addSeparator();
        mThucDon.add(miLuuCSDL);
        mThucDon.add(miDocCSDL);
        mThucDon.addSeparator();
        mThucDon.add(miThoat);

        JMenu mBaoCao = new JMenu("Báo cáo");
        miTopMon = new JMenuItem("Top món bán chạy");

        JMenu mBan = new JMenu("Bàn");
        mBan.add(new JMenuItem("Xem bàn"));

        bar.add(mThucDon);
        bar.add(mBan);
        bar.add(mBaoCao);
        mBaoCao.add(miTopMon);
        return bar;
    }

    // ------------------------------------------------------------------ sự kiện
    private void addEvents() {
        btnThem.addActionListener(e -> themMon());
        btnXoa.addActionListener(e -> xoaMon());
        btnLuuCSDL.addActionListener(e -> luuCSDL());
        btnDocCSDL.addActionListener(e -> docCSDL());
        miThem.addActionListener(e -> themMon());
        miXoa.addActionListener(e -> xoaMon());
        miLuuCSDL.addActionListener(e -> luuCSDL());
        miDocCSDL.addActionListener(e -> docCSDL());
        miTopMon.addActionListener(e -> baoCaoTopMon());
        miThoat.addActionListener(e -> dispose());

        cboLoai.addActionListener(e ->
                cboSize.setEnabled(KhoCSDL.LOAI_DO_UONG.equals(cboLoai.getSelectedItem())));
        cayThucDon.addTreeSelectionListener(e -> locTheoCay());
        tblMon.getSelectionModel().addListSelectionListener(e -> doLenForm());
    }

    // ------------------------------------------------------------------ thêm / xoá
    private void themMon() {
        String ma = txtMa.getText().trim();
        String ten = txtTen.getText().trim();
        if (ma.isEmpty() || ten.isEmpty()) {
            lblTrangThai.setText("  Mã và tên món không được rỗng");
            return;
        }
        double giaGoc;
        try {
            giaGoc = Double.parseDouble(txtGia.getText().trim());
        } catch (NumberFormatException ex) {
            lblTrangThai.setText("  Giá phải là số");
            return;
        }
        if (giaGoc <= 0) {
            lblTrangThai.setText("  Giá phải lớn hơn 0");
            return;
        }
        for (Mon m : dsMon) {
            if (m.getMa().equals(ma)) {
                lblTrangThai.setText("  Mã " + ma + " đã có trong thực đơn");
                return;
            }
        }
        boolean laDoUong = KhoCSDL.LOAI_DO_UONG.equals(cboLoai.getSelectedItem());
        Mon m = laDoUong
                ? new DoUong(ma, ten, giaGoc, String.valueOf(cboSize.getSelectedItem()))
                : new DoAn(ma, ten, giaGoc);
        dsMon.add(m);
        napBangMon();
        txtMa.setText("");
        txtTen.setText("");
        txtGia.setText("");
        lblTrangThai.setText("  Đã thêm " + m.getTen() + " — tổng " + dsMon.size() + " món");
    }

    private void xoaMon() {
        int dong = tblMon.getSelectedRow();
        if (dong < 0 || dong >= dsHienThi.size()) {
            lblTrangThai.setText("  Chưa chọn món nào");
            return;
        }
        Mon m = dsHienThi.get(dong);
        int chon = JOptionPane.showConfirmDialog(this,
                "Xoá món " + m.getMa() + " - " + m.getTen() + "?",
                "Xác nhận xoá", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (chon == JOptionPane.YES_OPTION) {
            dsMon.remove(m);
            napBangMon();
            lblTrangThai.setText("  Đã xoá món " + m.getMa());
        }
    }

    private void doLenForm() {
        int dong = tblMon.getSelectedRow();
        if (dong < 0 || dong >= dsHienThi.size()) {
            return;
        }
        Mon m = dsHienThi.get(dong);
        txtMa.setText(m.getMa());
        txtTen.setText(m.getTen());
        txtGia.setText(String.valueOf(m.getGiaGoc()));
        boolean laDoUong = m instanceof DoUong;
        cboLoai.setSelectedItem(laDoUong ? KhoCSDL.LOAI_DO_UONG : KhoCSDL.LOAI_DO_AN);
        if (laDoUong && ((DoUong) m).getSize() != null) {
            cboSize.setSelectedItem(((DoUong) m).getSize());
        }
    }

    // ------------------------------------------------------------------ JDBC
    private void luuCSDL() {
        try {
            KhoCSDL.taoBang();
            KhoCSDL.luuDanhSach(dsMon);
            lblTrangThai.setText("  Đã lưu " + dsMon.size() + " món vào quanan.db");
        } catch (SQLException ex) {
            lblTrangThai.setText("  Lỗi lưu CSDL: " + ex.getMessage());
            JOptionPane.showMessageDialog(this,
                    "Khong ghi duoc CSDL: " + ex.getMessage(),
                    "Lỗi CSDL", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void docCSDL() {
        try {
            List<Mon> doc = KhoCSDL.docDanhSach();
            dsMon.clear();
            dsMon.addAll(doc);
            napBangMon();
            lblTrangThai.setText("  Đã đọc " + doc.size() + " món từ quanan.db");
        } catch (SQLException ex) {
            lblTrangThai.setText("  Lỗi đọc CSDL: " + ex.getMessage());
            JOptionPane.showMessageDialog(this,
                    "Khong doc duoc CSDL: " + ex.getMessage(),
                    "Lỗi CSDL", JOptionPane.WARNING_MESSAGE);
        }
    }

    // ------------------------------------------------------------------ báo cáo Stream
    private void baoCaoTopMon() {
        List<Map.Entry<String, Integer>> top = BaoCao.topMonBanChay(dsPhieu, BaoCao.SO_MON_TOP);
        if (top.isEmpty()) {
            lblTrangThai.setText("  Chưa có phiếu nào đã thanh toán");
            return;
        }
        StringBuilder sb = new StringBuilder("Top món bán chạy:\n");
        Map<String, Double> doanhThu = BaoCao.doanhThuTheoMon(dsPhieu);
        for (Map.Entry<String, Integer> e : top) {
            sb.append("  ").append(tenMon(e.getKey()))
                    .append(" — SL ").append(e.getValue())
                    .append(" — ").append(Mon.TIEN.format(doanhThu.getOrDefault(e.getKey(), 0.0)))
                    .append(" đ\n");
        }
        JOptionPane.showMessageDialog(this, sb.toString(), "Báo cáo", JOptionPane.INFORMATION_MESSAGE);
    }

    private String tenMon(String ma) {
        for (Mon m : dsMon) {
            if (m.getMa().equals(ma)) {
                return m.getTen();
            }
        }
        return ma;
    }

    // ------------------------------------------------------------------ cây và bảng
    private void locTheoCay() {
        DefaultMutableTreeNode nut =
                (DefaultMutableTreeNode) cayThucDon.getLastSelectedPathComponent();
        if (nut == null) {
            return;
        }
        String nhan = String.valueOf(nut.getUserObject());
        boolean locDoAn = "Đồ ăn".equals(nhan);
        boolean locDoUong = "Đồ uống".equals(nhan);
        if (!locDoAn && !locDoUong) {
            napBangMon();
            lblTrangThai.setText("  " + nhan);
            return;
        }
        dsHienThi.clear();
        dtmMon.setRowCount(0);
        for (Mon m : dsMon) {
            boolean laDoUong = m instanceof DoUong;
            if ((locDoUong && laDoUong) || (locDoAn && !laDoUong)) {
                dsHienThi.add(m);
                dtmMon.addRow(new Object[]{m.getMa(), m.getTen(), loaiCua(m), Mon.TIEN.format(m.tinhGia())});
            }
        }
        lblTrangThai.setText("  " + nhan + ": " + dsHienThi.size() + " món");
    }

    private String loaiCua(Mon m) {
        return m instanceof DoUong ? KhoCSDL.LOAI_DO_UONG : KhoCSDL.LOAI_DO_AN;
    }

    private void napBangMon() {
        dsHienThi.clear();
        dsHienThi.addAll(dsMon);
        dtmMon.setRowCount(0);
        for (Mon m : dsHienThi) {
            dtmMon.addRow(new Object[]{m.getMa(), m.getTen(), loaiCua(m), Mon.TIEN.format(m.tinhGia())});
        }
    }

    // ------------------------------------------------------------------ dữ liệu mẫu
    private void fakeData() {
        dsMon.addAll(Mon.danhSachMau());

        dsBan.add(new Ban("B1", "Trong nhà", 2));
        dsBan.add(new Ban("B2", "Trong nhà", 4));
        dsBan.add(new Ban("B3", "Trong nhà", 4));
        dsBan.add(new Ban("B4", "Trong nhà", 6));
        dsBan.add(new Ban("B5", "Sân vườn", 4));
        dsBan.add(new Ban("B6", "Sân vườn", 6));

        KhachHang an = new KhachVIP("K01", "An", "0901234567", 60);
        KhachHang binh = new KhachThuong("K02", "Bình", "0907654321");

        PhieuGoiMon p1 = new PhieuGoiMon("P01", dsBan.get(1), binh,
                LocalDateTime.now().minusDays(1).withHour(12).withMinute(0));
        p1.themDong(new DongMon("M01", "Phở bò", 2, 45000, ""));
        p1.themDong(new DongMon("U02", "Trà đào cam sả", 1, 36000, ""));
        p1.setDaThanhToan(true);
        dsPhieu.add(p1);

        PhieuGoiMon p2 = new PhieuGoiMon("P02", dsBan.get(2), an,
                LocalDateTime.now().withHour(19).withMinute(0));
        p2.themDong(new DongMon("M01", "Phở bò", 1, 45000, ""));
        p2.themDong(new DongMon("M02", "Cơm rang dương châu", 1, 55000, ""));
        p2.setDaThanhToan(true);
        dsPhieu.add(p2);

        napBangMon();
        lblTrangThai.setText("  Dữ liệu mẫu: " + dsMon.size() + " món, "
                + dsBan.size() + " bàn, " + dsPhieu.size() + " phiếu");
    }
}
