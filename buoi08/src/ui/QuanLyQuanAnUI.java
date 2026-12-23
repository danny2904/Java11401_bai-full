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
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.util.ArrayList;
import java.util.HashMap;

/**
 * Buổi 8 — cửa sổ chính QuanLyQuanAnUI: năm layout, listener cho nút / ô chọn / ô nhập,
 * thanh menu + popup menu và bảng phiếu đa hình theo giamGia() của loại khách.
 *
 * Bài tập 1: BorderLayout — lblTieuDe NORTH, panelBen (BoxLayout Y_AXIS: bốn nút Thực đơn /
 *            Bàn / Phiếu / Báo cáo cùng lblTongTien) WEST, panelNut (FlowLayout) SOUTH,
 *            panelChinh ở CENTER dùng CardLayout cardNoiDung với bốn thẻ
 *            thucdon, ban, phieu, baocao; panelForm dùng GridLayout 3 x 2.
 * Bài tập 2: btnThem, btnXoa, btnTim, lblTrangThai; MỘT ActionListener dùng chung đọc
 *            e.getSource(); btnTim gọi timMonTheoMa() tra monTheoMa (HashMap<String, Mon>).
 * Bài tập 3: ItemListener cho cboSize (chỉ xử lý ItemEvent.SELECTED) và chkConBan;
 *            ActionListener cho txtMa (nhấn Enter là tra mã).
 * Bài tập 4: JMenuBar bốn menu (thucDonMenu có miThemMon, miXoaMon, miTimMon);
 *            JPopupMenu bốn mục gắn vào areaPhieu bằng setComponentPopupMenu.
 * Bài tập 5: KhachHang trừu tượng -> KhachThuong, KhachVIP; dsPhieu; veBangPhieu(areaPhieu, dsPhieu)
 *            tính cột Tien bằng p.getKhach().giamGia().
 *
 * Chạy: javac --release 21 -d out src/model/*.java src/ui/*.java src/test/*.java
 *       java -cp out test.TestQuanLyQuanAnUI
 */
public class QuanLyQuanAnUI extends JFrame {

    // --- Bài tập 4: thanh menu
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

    // --- Bài tập 4: popup menu cho areaPhieu
    private JPopupMenu popupPhieu = new JPopupMenu();
    private JMenuItem miPopupThemDong = new JMenuItem("Them dong mon");
    private JMenuItem miPopupBotDong = new JMenuItem("Bot dong dang chon");
    private JMenuItem miPopupGhiChu = new JMenuItem("Ghi chu cho mon");
    private JMenuItem miPopupXoaDong = new JMenuItem("Xoa dong");

    // --- Bài tập 1: năm layout
    private JLabel lblTieuDe = new JLabel("QUAN LY QUAN AN - THUC DON");
    private JPanel panelBen = new JPanel();
    private JPanel panelNut = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 4));
    private JPanel panelChinh = new JPanel();
    private CardLayout cardNoiDung = new CardLayout();
    private JButton btnThucDon = new JButton("Thuc don");
    private JButton btnBan = new JButton("Ban");
    private JButton btnPhieu = new JButton("Phieu");
    private JButton btnBaoCao = new JButton("Bao cao");
    private JLabel lblTongTien = new JLabel("Tong tien: 0 d");

    // --- Bài tập 1: panelForm GridLayout 3 x 2 (ba nhãn + ba ô nhập)
    private JPanel panelForm = new JPanel(new GridLayout(3, 2, 4, 4));
    private JTextField txtMa = new JTextField("U05", 6);
    private JTextField txtTen = new JTextField("Tra vai", 14);
    private JTextField txtGia = new JTextField("32000", 7);

    // --- Bài tập 3: ô chọn trong thẻ Thực đơn
    private JRadioButton rdoDoAn = new JRadioButton("Do an");
    private JRadioButton rdoDoUong = new JRadioButton("Do uong", true);
    private ButtonGroup nhomLoai = new ButtonGroup();
    private JComboBox<String> cboSize = new JComboBox<>(new String[]{"S", "M", "L"});
    private JCheckBox chkConBan = new JCheckBox("Con ban", true);

    // --- Bài tập 2: thanh nút và nhãn trạng thái
    private JButton btnThem = new JButton("Them");
    private JButton btnXoa = new JButton("Xoa");
    private JButton btnTim = new JButton("Tim");
    private JLabel lblTrangThai = new JLabel("San sang");

    // --- bốn thẻ của cardNoiDung
    private JTextArea areaThucDon = new JTextArea(8, 30);
    private JTextArea areaBan = new JTextArea(8, 30);
    private JTextArea areaPhieu = new JTextArea(8, 30);
    private JTextArea areaBaoCao = new JTextArea(8, 30);

    // --- dữ liệu
    private ArrayList<Mon> dsMon = new ArrayList<Mon>();
    private HashMap<String, Mon> monTheoMa = new HashMap<String, Mon>();
    private ArrayList<KhachHang> dsKhach = new ArrayList<KhachHang>();
    private ArrayList<Ban> dsBan = new ArrayList<Ban>();
    private ArrayList<PhieuGoiMon> dsPhieu = new ArrayList<PhieuGoiMon>();
    private PhieuGoiMon phieuDangMo;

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
        setLayout(new BorderLayout(8, 8));

        // NORTH: tiêu đề
        lblTieuDe.setHorizontalAlignment(SwingConstants.CENTER);
        lblTieuDe.setFont(new Font("DejaVu Sans", Font.BOLD, 16));
        add(lblTieuDe, BorderLayout.NORTH);

        // WEST: panelBen — BoxLayout dọc, bốn nút chuyển thẻ + tổng tiền
        panelBen.setLayout(new BoxLayout(panelBen, BoxLayout.Y_AXIS));
        panelBen.setBorder(new EmptyBorder(8, 8, 8, 8));
        panelBen.add(btnThucDon);
        panelBen.add(Box.createVerticalStrut(6));
        panelBen.add(btnBan);
        panelBen.add(Box.createVerticalStrut(6));
        panelBen.add(btnPhieu);
        panelBen.add(Box.createVerticalStrut(6));
        panelBen.add(btnBaoCao);
        panelBen.add(Box.createVerticalStrut(12));
        panelBen.add(lblTongTien);
        add(panelBen, BorderLayout.WEST);

        // CENTER: panelChinh — CardLayout bốn thẻ
        panelChinh.setLayout(cardNoiDung);
        panelChinh.add(taoTheThucDon(), "thucdon");
        panelChinh.add(taoThe(areaBan), "ban");
        panelChinh.add(taoThe(areaPhieu), "phieu");
        panelChinh.add(taoThe(areaBaoCao), "baocao");
        add(panelChinh, BorderLayout.CENTER);

        // SOUTH: panelNut — FlowLayout, ba nút + nhãn trạng thái
        panelNut.add(btnThem);
        panelNut.add(btnXoa);
        panelNut.add(btnTim);
        panelNut.add(Box.createHorizontalStrut(12));
        panelNut.add(lblTrangThai);
        add(panelNut, BorderLayout.SOUTH);

        // Bài tập 4: thanh menu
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

        // Bài tập 4: popup menu gắn vào areaPhieu — không cần viết MouseListener
        popupPhieu.add(miPopupThemDong);
        popupPhieu.add(miPopupBotDong);
        popupPhieu.add(miPopupGhiChu);
        popupPhieu.add(miPopupXoaDong);
        areaPhieu.setComponentPopupMenu(popupPhieu);
    }

    /** Thẻ Thực đơn: panelForm (GridLayout 3 x 2) + hàng ô chọn + areaThucDon. */
    private JPanel taoTheThucDon() {
        panelForm.add(new JLabel("Ma mon:"));
        panelForm.add(txtMa);
        panelForm.add(new JLabel("Ten mon:"));
        panelForm.add(txtTen);
        panelForm.add(new JLabel("Gia goc:"));
        panelForm.add(txtGia);

        rdoDoAn.setSelected(true);
        nhomLoai.add(rdoDoAn);
        nhomLoai.add(rdoDoUong);
        JPanel panelChon = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 2));
        panelChon.add(rdoDoAn);
        panelChon.add(rdoDoUong);
        panelChon.add(cboSize);
        panelChon.add(chkConBan);

        JPanel panelTren = new JPanel(new BorderLayout(6, 6));
        panelTren.add(panelForm, BorderLayout.CENTER);
        panelTren.add(panelChon, BorderLayout.SOUTH);

        areaThucDon.setEditable(false);
        areaThucDon.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));

        JPanel the = new JPanel(new BorderLayout(6, 6));
        the.setBorder(new EmptyBorder(6, 6, 6, 6));
        the.add(panelTren, BorderLayout.NORTH);
        the.add(new JScrollPane(areaThucDon), BorderLayout.CENTER);
        return the;
    }

    /** Một thẻ chỉ có vùng chữ (Bàn / Phiếu / Báo cáo). */
    private JPanel taoThe(JTextArea area) {
        area.setEditable(false);
        area.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        JPanel the = new JPanel(new BorderLayout());
        the.setBorder(new EmptyBorder(6, 6, 6, 6));
        the.add(new JScrollPane(area), BorderLayout.CENTER);
        return the;
    }

    // ------------------------------------------------------------------ sự kiện
    private void addEvents() {
        // Bài tập 1: bốn nút trên panelBen đổi thẻ của cardNoiDung
        btnThucDon.addActionListener(e -> cardNoiDung.show(panelChinh, "thucdon"));
        btnBan.addActionListener(e -> cardNoiDung.show(panelChinh, "ban"));
        btnPhieu.addActionListener(e -> cardNoiDung.show(panelChinh, "phieu"));
        btnBaoCao.addActionListener(e -> cardNoiDung.show(panelChinh, "baocao"));

        // Bài tập 2: MỘT listener dùng chung — e.getSource() cho biết nút nào vừa bấm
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
                    timMonTheoMa();
                }
            }
        };
        btnThem.addActionListener(nutChung);
        btnXoa.addActionListener(nutChung);
        btnTim.addActionListener(nutChung);

        // Bài tập 3: cboSize dùng ItemListener — chỉ xử lý khi mục được CHỌN
        cboSize.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                if (e.getStateChange() == ItemEvent.SELECTED)
                    lblTrangThai.setText("Size: " + cboSize.getSelectedItem());
            }
        });

        // Bài tập 3: chkConBan dùng ItemListener — đổi lblTrangThai giữa Con ban / Ngung ban
        chkConBan.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                if (e.getStateChange() == ItemEvent.SELECTED)
                    lblTrangThai.setText("Con ban");
                else
                    lblTrangThai.setText("Ngung ban");
            }
        });

        // Bài tập 3: txtMa dùng ActionListener — nhấn Enter là tra mã
        txtMa.addActionListener(e -> traTheoTxtMa());

        // Bài tập 4: mỗi mục menu gọi hàm riêng rồi báo về lblTrangThai
        miThemMon.addActionListener(e -> {
            cardNoiDung.show(panelChinh, "thucdon");
            lblTrangThai.setText("Menu Theu don: Them mon");
            themMon();
        });
        miXoaMon.addActionListener(e -> {
            cardNoiDung.show(panelChinh, "thucdon");
            lblTrangThai.setText("Menu Thuc don: Xoa mon");
            xoaMon();
        });
        miTimMon.addActionListener(e -> {
            cardNoiDung.show(panelChinh, "thucdon");
            lblTrangThai.setText("Menu Thuc don: Tim mon");
            timMonTheoMa();
        });
        miXemBan.addActionListener(e -> {
            cardNoiDung.show(panelChinh, "ban");
            lblTrangThai.setText("Menu Ban: Xem ban");
        });
        miXemPhieu.addActionListener(e -> {
            cardNoiDung.show(panelChinh, "phieu");
            veBangPhieu(areaPhieu, dsPhieu);
            lblTrangThai.setText("Menu Phieu: Xem phieu");
        });
        miThanhToan.addActionListener(e -> {
            cardNoiDung.show(panelChinh, "phieu");
            lblTrangThai.setText("Menu Phieu: Thanh toan");
            thongBaoThanhToan();
        });
        miDoanhThu.addActionListener(e -> {
            cardNoiDung.show(panelChinh, "baocao");
            lblTrangThai.setText("Menu Bao cao: Doanh thu");
            hienThiBaoCao();
        });

        // Bài tập 4: bốn mục popup — mỗi mục một phương thức in một dòng vào lblTrangThai
        miPopupThemDong.addActionListener(e -> popupThemDongMon());
        miPopupBotDong.addActionListener(e -> popupBotDongDangChon());
        miPopupGhiChu.addActionListener(e -> popupGhiChuChoMon());
        miPopupXoaDong.addActionListener(e -> popupXoaDong());
    }

    // ------------------------------------------------------------------ xử lý nút / ô nhập
    /** Nút Them: đọc panelForm, chặn mã trùng / giá <= 0 rồi thêm vào dsMon + monTheoMa. */
    private void themMon() {
        String ma = txtMa.getText().trim();
        String ten = txtTen.getText().trim();
        String giaNhap = txtGia.getText().trim();

        if (ma.isEmpty() || ten.isEmpty()) {
            noiTrangThai("Ma va ten mon khong duoc rong");
            return;
        }
        if (monTheoMa.containsKey(ma)) {
            noiTrangThai("Ma mon da ton tai: " + ma);
            return;
        }
        double gia;
        try {
            gia = Double.parseDouble(giaNhap);
        } catch (NumberFormatException ex) {
            noiTrangThai("Gia phai la so");
            return;
        }
        if (gia <= 0) {
            noiTrangThai("Gia phai lon hon 0");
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
            noiTrangThai("Du lieu khong hop le");
            return;
        }
        dsMon.add(m);
        monTheoMa.put(m.getMa(), m);
        hienThiThucDon();
        noiTrangThai("da them mon " + m.getMa());
    }

    /** Nút Xoa: xoá món có mã đang gõ trong txtMa. */
    private void xoaMon() {
        String ma = txtMa.getText().trim();
        if (ma.isEmpty()) {
            noiTrangThai("Chua nhap ma mon can xoa");
            return;
        }
        Mon m = monTheoMa.remove(ma);
        if (m == null) {
            noiTrangThai("Khong co mon " + ma);
            return;
        }
        dsMon.remove(m);
        hienThiThucDon();
        noiTrangThai("da xoa mon " + ma);
    }

    /** Nút Tim: tra monTheoMa theo mã trong txtMa. */
    private void timMonTheoMa() {
        String ma = txtMa.getText().trim();
        if (ma.isEmpty()) {
            lblTrangThai.setText("Ma khong duoc rong");
            return;
        }
        Mon m = monTheoMa.get(ma);
        if (m != null)
            lblTrangThai.setText(m.toString());
        else
            lblTrangThai.setText("Khong co mon " + ma);
    }

    /** Nhấn Enter trong txtMa: rỗng thì báo, có mã thì tra như nút Tim. */
    private void traTheoTxtMa() {
        String ma = txtMa.getText().trim();
        if (ma.isEmpty()) {
            lblTrangThai.setText("Ma khong duoc rong");
            return;
        }
        Mon m = monTheoMa.get(ma);
        lblTrangThai.setText(m != null ? m.toString() : "Khong co mon " + ma);
    }

    /** Nối thêm một mẩu vào sau dòng trạng thái đang có (để còn thấy "Ban vua bam: ..."). */
    private void noiTrangThai(String them) {
        lblTrangThai.setText(lblTrangThai.getText() + " · " + them);
    }

    // ------------------------------------------------------------------ popup
    private void popupThemDongMon() {
        lblTrangThai.setText("Popup: Them dong mon");
    }

    private void popupBotDongDangChon() {
        lblTrangThai.setText("Popup: Bot dong dang chon");
    }

    private void popupGhiChuChoMon() {
        lblTrangThai.setText("Popup: Ghi chu cho mon");
    }

    private void popupXoaDong() {
        lblTrangThai.setText("Popup: Xoa dong");
    }

    private void thongBaoThanhToan() {
        PhieuGoiMon p = phieuDangMo;
        String msg = "Phieu " + p.getMa() + " — ban " + p.tenBan() + "\n"
                + "Khach " + p.getKhach().getTen() + " (" + p.getKhach().loaiKhach() + "): giam "
                + Math.round(p.getKhach().giamGia() * 100) + "%\n"
                + "Tam tinh: " + Mon.TIEN.format(p.tinhTienPhieu()) + " d\n"
                + "Phai tra: " + Mon.TIEN.format(p.tinhTienSauGiam()) + " d";
        JOptionPane.showMessageDialog(this, msg, "Thanh toan phieu " + p.getMa(),
                JOptionPane.INFORMATION_MESSAGE);
    }

    // ------------------------------------------------------------------ hiển thị
    /** Nhóm của món lấy theo lớp thực (đa hình): Do uong hay Do an. */
    private static String nhomCua(Mon m) {
        return m instanceof DoUong ? "Do uong" : "Do an";
    }

    /** Size chỉ có ở DoUong; DoAn trả "-". */
    private static String sizeCua(Mon m) {
        return m instanceof DoUong ? ((DoUong) m).getSize() : "-";
    }

    /** Bảng chữ của thẻ Thực đơn: một dòng mỗi món trong dsMon. */
    private void hienThiThucDon() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%-5s %-22s %-8s %-6s %-12s %s%n",
                "Ma", "Ten mon", "Loai", "Size", "Gia ban", "Trang thai"));
        sb.append("-------------------------------------------------------------------\n");
        for (Mon m : dsMon) {
            sb.append(String.format("%-5s %-22s %-8s %-6s %-12s %s%n",
                    m.getMa(), m.getTen(), nhomCua(m), sizeCua(m),
                    Mon.TIEN.format(m.tinhGia()) + " d",
                    m.isConBan() ? "con ban" : "ngung ban"));
        }
        sb.append("Tong: ").append(dsMon.size()).append(" mon");
        areaThucDon.setText(sb.toString());
        capNhatTongTien();
    }

    /** Thẻ Bàn: danh sách bàn của quán. */
    private void hienThiBan() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%-6s %-12s %-10s %s%n", "Ma ban", "Khu vuc", "Suc chua", "Trang thai"));
        for (Ban b : dsBan) {
            sb.append(String.format("%-6s %-12s %-10s %s%n",
                    b.getMaBan(), b.getKhuVuc(), b.getSucChua() + " cho",
                    b.isDangPhucVu() ? "dang phuc vu" : "trong"));
        }
        areaBan.setText(sb.toString());
    }

    /**
     * Bài tập 5 — bảng phiếu đa hình: cột Tien tính bằng p.getKhach().giamGia().
     * Cùng một vòng for nhưng KhachThuong (0%) và KhachVIP (10%) cho hai số khác nhau.
     */
    private void veBangPhieu(JTextArea area, ArrayList<PhieuGoiMon> ds) {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%-6s %-6s %-12s %-8s %-12s %s%n",
                "Phieu", "Ban", "Khach", "Loai", "Tien", "Phai tra"));
        sb.append("-------------------------------------------------------------------\n");
        double tong = 0;
        for (PhieuGoiMon p : ds) {
            KhachHang k = p.getKhach();
            double tien = p.tinhTienPhieu() * (1 - k.giamGia());
            tong += tien;
            sb.append(String.format("%-6s %-6s %-12s %-8s %-12s %s%n",
                    p.getMa(), p.tenBan(), k.getTen(), k.loaiKhach(),
                    Mon.TIEN.format(p.tinhTienPhieu()) + " d",
                    Mon.TIEN.format(tien) + " d"));
        }
        sb.append("-------------------------------------------------------------------\n");
        sb.append("Tong phai thu: ").append(Mon.TIEN.format(tong)).append(" d");
        area.setText(sb.toString());
    }

    /** Thẻ Báo cáo: doanh thu tạm tính theo từng loại khách. */
    private void hienThiBaoCao() {
        double thuong = 0;
        double vip = 0;
        for (PhieuGoiMon p : dsPhieu) {
            if (p.getKhach() instanceof KhachVIP)
                vip += p.tinhTienSauGiam();
            else
                thuong += p.tinhTienSauGiam();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Doanh thu tam tinh\n");
        sb.append("----------------------------------------\n");
        sb.append(String.format("Khach thuong : %-12s%n", Mon.TIEN.format(thuong) + " d"));
        sb.append(String.format("Khach VIP    : %-12s%n", Mon.TIEN.format(vip) + " d"));
        sb.append(String.format("Tong         : %-12s%n", Mon.TIEN.format(thuong + vip) + " d"));
        sb.append("So phieu     : ").append(dsPhieu.size());
        areaBaoCao.setText(sb.toString());
    }

    private void capNhatTongTien() {
        double tong = 0;
        for (PhieuGoiMon p : dsPhieu) {
            tong += p.tinhTienSauGiam();
        }
        lblTongTien.setText("Tong: " + Mon.TIEN.format(tong) + " d");
    }

    // ------------------------------------------------------------------ dữ liệu mẫu
    private void fakeData() {
        // 12 món: 8 đồ ăn + 4 đồ uống (như thực đơn mẫu của quán)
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

        // 3 khách: An thuong, Binh VIP 60 diem, Chi VIP 50 diem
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

        // 2 phiếu: P01 bàn B1 khách thường An; P02 bàn B2 khách VIP Binh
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

        hienThiThucDon();
        hienThiBan();
        veBangPhieu(areaPhieu, dsPhieu);
        hienThiBaoCao();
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
