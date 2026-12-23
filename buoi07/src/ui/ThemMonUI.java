package ui;

import model.DoAn;
import model.DoUong;
import model.Mon;

import javax.swing.*;
import java.awt.*;

/**
 * Buổi 7 — cửa sổ thêm món của ứng dụng QuanLyQuanAn (Bài tập 1 → 5).
 *
 * Bài tập 1: khung JFrame "Quan ly quan an", 820x560, panelForm ở NORTH,
 *            panelDanhSach ở CENTER; main gọi SwingUtilities.invokeLater.
 * Bài tập 2: thêm txtMa, txtTen, txtGia, btnThem, lblKetQua.
 * Bài tập 3: areaThucDon (setEditable(false)) trong JScrollPane; chkConBan;
 *            rdoDoAn/rdoDoUong gom trong buttonGroupDoAnDoUong; lblLoai, lblTrangThai.
 * Bài tập 4: cboSize, sliderGiam, lblSize, lblGiam.
 * Bài tập 5: themMon() chọn lớp con (radio Đồ ăn/Đồ uống -> new DoAn / new DoUong), đặt conBan
 *            rồi append một dòng vào areaThucDon; sliderGiam chỉ luyện ChangeListener.
 *
 * Chạy: javac --release 21 -d out src/model/*.java src/ui/*.java src/test/*.java
 *       java -cp out test.TestThemMonUI
 */
public class ThemMonUI extends JFrame {

    // --- Bài tập 2
    private JTextField txtMa = new JTextField(5);
    private JTextField txtTen = new JTextField(12);
    private JTextField txtGia = new JTextField(7);
    private JButton btnThem = new JButton("Them mon");
    private JLabel lblKetQua = new JLabel(" ");

    // --- Bài tập 3
    private JTextArea areaThucDon = new JTextArea(8, 30);
    private JCheckBox chkConBan = new JCheckBox("Con ban", true);
    private JRadioButton rdoDoAn = new JRadioButton("Do an", true);
    private JRadioButton rdoDoUong = new JRadioButton("Do uong");
    private ButtonGroup buttonGroupDoAnDoUong = new ButtonGroup();
    private JLabel lblLoai = new JLabel("Loai: Do an");
    private JLabel lblTrangThai = new JLabel("Con ban");

    // --- Bài tập 4
    private JComboBox<String> cboSize = new JComboBox<>(new String[]{"S", "M", "L"});
    private JSlider sliderGiam = new JSlider(0, 50, 0);
    private JLabel lblSize = new JLabel("Size: S");
    private JLabel lblGiam = new JLabel("Giam 0%");

    // --- hai JPanel của Bài tập 1
    private JPanel panelForm = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
    private JPanel panelDanhSach = new JPanel(new BorderLayout());

    public ThemMonUI() {
        super("Quan ly quan an");
        setSize(820, 560);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        addControls();
        addEvents();
    }

    /** Bài tập 1: mở cửa sổ trên luồng sự kiện của Swing. */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ThemMonUI().setVisible(true));
    }

    // ------------------------------------------------------------------ giao diện
    private void addControls() {
        setLayout(new BorderLayout(6, 6));

        // panelForm (NORTH): nhãn chào quán + các ô nhập của Bài tập 2, 3, 4
        panelForm.add(new JLabel("Quan an Nha Minh - nhap mon"));
        panelForm.add(new JLabel("Ma mon:"));
        panelForm.add(txtMa);
        panelForm.add(new JLabel("Ten mon:"));
        panelForm.add(txtTen);
        panelForm.add(new JLabel("Gia goc:"));
        panelForm.add(txtGia);

        // hai radio phải gom vào cùng một ButtonGroup trước khi add vào panel
        buttonGroupDoAnDoUong.add(rdoDoAn);
        buttonGroupDoAnDoUong.add(rdoDoUong);
        panelForm.add(rdoDoAn);
        panelForm.add(rdoDoUong);

        panelForm.add(cboSize);
        panelForm.add(chkConBan);
        panelForm.add(new JLabel("Giam %:"));
        sliderGiam.setMajorTickSpacing(10);
        sliderGiam.setPaintTicks(true);
        sliderGiam.setPreferredSize(new Dimension(140, 40));
        panelForm.add(sliderGiam);

        panelForm.add(btnThem);
        panelForm.add(lblKetQua);
        panelForm.add(lblLoai);
        panelForm.add(lblSize);
        panelForm.add(lblGiam);
        panelForm.add(lblTrangThai);
        add(panelForm, BorderLayout.NORTH);

        // panelDanhSach (CENTER): nhãn Thuc don + vùng chữ areaThucDon trong JScrollPane
        areaThucDon.setEditable(false);
        areaThucDon.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        panelDanhSach.add(new JLabel("Thuc don"), BorderLayout.NORTH);
        panelDanhSach.add(new JScrollPane(areaThucDon), BorderLayout.CENTER);
        add(panelDanhSach, BorderLayout.CENTER);
    }

    // ------------------------------------------------------------------ sự kiện
    private void addEvents() {
        btnThem.addActionListener(e -> themMon());

        // Bài tập 3: chọn radio thì lblLoai đổi theo
        rdoDoAn.addActionListener(e -> capNhatLoai());
        rdoDoUong.addActionListener(e -> capNhatLoai());

        // Bài tập 3: tích / bỏ tích Con ban thì lblTrangThai đổi
        chkConBan.addActionListener(e -> {
            if (chkConBan.isSelected())
                lblTrangThai.setText("Con ban");
            else
                lblTrangThai.setText("Ngung ban");
        });

        // Bài tập 4: combo dùng ActionListener; slider dùng ChangeListener
        cboSize.addActionListener(e -> lblSize.setText("Size: " + cboSize.getSelectedItem()));
        sliderGiam.addChangeListener(e -> lblGiam.setText("Giam " + sliderGiam.getValue() + "%"));
    }

    private void capNhatLoai() {
        lblLoai.setText("Loai: " + (rdoDoAn.isSelected() ? "Do an" : "Do uong"));
    }

    /**
     * Bài tập 5: đọc form, tạo đối tượng lớp con đúng loại (DoAn / DoUong — biến kiểu Mon),
     * đặt conBan rồi append một dòng vào areaThucDon.
     * Giá trống hoặc không phải số -> "Gia phai la so"; dữ liệu sai -> "Du lieu khong hop le".
     */
    private void themMon() {
        try {
            String ma = txtMa.getText().trim();
            String ten = txtTen.getText().trim();
            double gia = Double.parseDouble(txtGia.getText().trim());
            String size = (String) cboSize.getSelectedItem();

            Mon m;
            if (rdoDoUong.isSelected()) {
                m = new DoUong(ma, ten, gia, size);
            } else {
                m = new DoAn(ma, ten, gia);
            }
            m.setConBan(chkConBan.isSelected());

            if (m.getMa() == null || m.getTen() == null || m.getGiaGoc() <= 0) {
                areaThucDon.append("Du lieu khong hop le\n");
                lblKetQua.setText("Du lieu khong hop le");
                return;
            }
            areaThucDon.append(m.toString() + "\n");
            lblKetQua.setText("Da nhap: " + m.getMa() + " - " + m.getTen() + " - " + m.getGiaGoc());
            txtMa.setText("");
            txtTen.setText("");
            txtGia.setText("");
        } catch (NumberFormatException ex) {
            lblKetQua.setText("Gia phai la so");
            areaThucDon.append("Gia phai la so\n");
        }
    }
}
