package ui;

import model.DoUong;
import model.Mon;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JSlider;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;

/**
 * Buổi 7 — form thêm món: nhập mã, tên, giá; chọn đồ ăn / đồ uống; chọn size, còn bán;
 * kéo slider giảm giá. Nút Thêm món đọc form rồi nối một dòng vào areaThucDon.
 * Khuôn: constructor gọi addControls() → addEvents().
 */
public class ThemMonUI extends JFrame {

    private JTextField txtMa;
    private JTextField txtTen;
    private JTextField txtGia;
    private JRadioButton rdoDoAn;
    private JRadioButton rdoDoUong;
    private JComboBox<String> cboSize;
    private JCheckBox chkConBan;
    private JSlider sliderGiam;
    private JLabel lblSize;
    private JLabel lblGiam;
    private JLabel lblKetQua;
    private JTextArea areaThucDon;
    private JButton btnThem;

    public ThemMonUI(String title) {
        super(title);
        addControls();
        addEvents();
    }

    public void showWindow() {
        setSize(820, 560);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setVisible(true);
    }

    private void addControls() {
        txtMa = new JTextField(8);
        txtTen = new JTextField(16);
        txtGia = new JTextField(8);
        rdoDoAn = new JRadioButton("Đồ ăn", true);
        rdoDoUong = new JRadioButton("Đồ uống");
        ButtonGroup nhomLoai = new ButtonGroup();
        nhomLoai.add(rdoDoAn);
        nhomLoai.add(rdoDoUong);
        cboSize = new JComboBox<String>(new String[]{"S", "M", "L"});
        cboSize.setSelectedItem("M");
        cboSize.setEnabled(false);
        chkConBan = new JCheckBox("Còn bán", true);
        sliderGiam = new JSlider(0, 50, 0);
        sliderGiam.setMajorTickSpacing(10);
        sliderGiam.setPaintTicks(true);
        lblSize = new JLabel("Size M");
        lblGiam = new JLabel("Giảm 0%");

        btnThem = new JButton("Thêm món");
        lblKetQua = new JLabel("  Nhập thông tin món rồi bấm Thêm món");
        lblKetQua.setBorder(new EmptyBorder(6, 6, 6, 6));

        JPanel pnDong1 = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        pnDong1.add(new JLabel("Mã"));
        pnDong1.add(txtMa);
        pnDong1.add(new JLabel("Tên"));
        pnDong1.add(txtTen);
        pnDong1.add(new JLabel("Giá"));
        pnDong1.add(txtGia);

        JPanel pnDong2 = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        pnDong2.add(rdoDoAn);
        pnDong2.add(rdoDoUong);
        pnDong2.add(cboSize);
        pnDong2.add(lblSize);
        pnDong2.add(chkConBan);

        JPanel pnDong3 = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        pnDong3.add(new JLabel("Giảm giá"));
        pnDong3.add(sliderGiam);
        pnDong3.add(lblGiam);
        pnDong3.add(btnThem);

        JPanel pnForm = new JPanel(new GridLayout(3, 1));
        pnForm.add(pnDong1);
        pnForm.add(pnDong2);
        pnForm.add(pnDong3);

        areaThucDon = new JTextArea();
        areaThucDon.setEditable(false);
        areaThucDon.setFont(new Font("DejaVu Sans", Font.PLAIN, 13));

        JPanel root = new JPanel(new BorderLayout());
        root.add(pnForm, BorderLayout.NORTH);
        root.add(new JScrollPane(areaThucDon), BorderLayout.CENTER);
        root.add(lblKetQua, BorderLayout.SOUTH);
        setContentPane(root);
    }

    private void addEvents() {
        rdoDoUong.addActionListener(e -> {
            cboSize.setEnabled(true);
            lblSize.setText("Size " + cboSize.getSelectedItem());
        });
        rdoDoAn.addActionListener(e -> {
            cboSize.setEnabled(false);
            lblSize.setText("Theo suất");
        });
        cboSize.addActionListener(e ->
                lblSize.setText("Size " + cboSize.getSelectedItem()));
        sliderGiam.addChangeListener(e ->
                lblGiam.setText("Giảm " + sliderGiam.getValue() + "%"));
        btnThem.addActionListener(e -> themMon());
    }

    private void themMon() {
        String ma = txtMa.getText().trim();
        String ten = txtTen.getText().trim();
        if (ma.isEmpty() || ten.isEmpty()) {
            lblKetQua.setText("  Ma va ten khong duoc rong");
            return;
        }
        double giaGoc;
        try {
            giaGoc = Double.parseDouble(txtGia.getText().trim());
        } catch (NumberFormatException ex) {
            lblKetQua.setText("  Gia phai la so");
            return;
        }
        if (giaGoc <= 0) {
            lblKetQua.setText("  Gia phai lon hon 0");
            return;
        }
        Mon m = rdoDoUong.isSelected()
                ? new DoUong(ma, ten, giaGoc, String.valueOf(cboSize.getSelectedItem()))
                : new model.DoAn(ma, ten, giaGoc);
        m.setConBan(chkConBan.isSelected());
        areaThucDon.append(m + (sliderGiam.getValue() > 0 ? "\tgiam " + sliderGiam.getValue() + "%" : "") + "\n");
        lblKetQua.setText("  Da nhap: " + ma + " - " + ten + " - " + Mon.TIEN.format(m.tinhGia()));
        txtMa.setText("");
        txtTen.setText("");
        txtGia.setText("");
    }
}
