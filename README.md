# Lập trình nâng cao (11401) — mã nguồn bài giải đầy đủ

Mã nguồn **bản full** của phần bài giải môn Lập trình nâng cao (11401): mỗi buổi một thư mục,
đúng cây tệp và đúng thứ tự bài tập như phiếu. Tự làm trước bằng **bản khuyết**
(https://github.com/danny2904/Java11401_bai-giai — khung mã để trống phần xử lý), xem bài giải
trong phiếu, rồi đối chiếu với thư mục tương ứng ở đây.

- Yêu cầu: **JDK 21** trở lên (`javac --release 21`).
- Buổi 10–11 đã kèm sẵn `quanan.db` và hai tệp jar trong `lib/` (`sqlite-jdbc-3.46.1.3.jar`,
  `junit-platform-console-standalone-1.10.2.jar`) — không cần tải thêm.
- Thư mục `out/` và tệp `.class` sinh ra khi biên dịch, không nằm trong repo.

## Bảng thư mục

| Buổi | Thư mục | Nội dung | Lệnh chạy (từ trong thư mục đó) |
|---|---|---|---|
| 1 | `buoi01/baitap1…baitap5/` | 10 chương trình lẻ: `HelloJava`, `KiemTraKieu`, `Bai3_Cau1–3`, `Bai4_Cau1–3`, `Bai4_TinhTien`, `XuLyTen` | `cd buoi01/baitap3 && javac --release 21 Bai3_Cau1.java && java Bai3_Cau1` |
| 2 | `buoi02/baitap1…baitap5/` | 18 chương trình lẻ: điều kiện, vòng lặp, mảng | `cd buoi02/baitap4 && javac --release 21 Bai4_Cau1.java && java Bai4_Cau1` |
| 3 | `buoi03/baitap1a, 1b, 2, 3, 4a, 4b/` | 6 trạng thái lũy tiến của `Mon`, `KhachHang`, `Ban`, `TestApp` (thuộc tính public → constructor → đóng gói + setter kiểm tra → static → `toString` → `equals`) | `cd buoi03/baitap4b && javac -d out src/model/*.java src/test/*.java && java -cp out test.TestApp` |
| 4 | `buoi04/src/` | Kế thừa: `Nguoi`, `KhachHang`, `NhanVien`, `Mon`, `DoAn`, `DoUong`, `Ban` | `cd buoi04 && javac -d out src/model/*.java src/test/*.java && java -cp out test.TestApp` |
| 5 | `buoi05/src/` | Đa hình + trừu tượng: `HienThi`, `Kho`, `KhoCoGia`, `HoaDon`, `KhachThuong`, `KhachVIP` | `cd buoi05 && javac -d out src/model/*.java src/test/*.java && java -cp out test.TestApp` |
| 6 | `buoi06/src/` | Ngoại lệ + `ChinhSachGiamGia`, `PhieuGoiMon`, `DongMon`, `DemGio` | `cd buoi06 && javac -d out src/model/*.java src/test/*.java && java -cp out test.TestApp` |
| 7 | `buoi07/src/` | Swing cơ bản: `Mon` (trừu tượng), `DoAn`, `DoUong`, `ThemMonUI` | `cd buoi07 && javac -d out src/model/*.java src/ui/*.java src/test/*.java && java -cp out test.TestThemMonUI` |
| 8 | `buoi08/src/` | Layout, sự kiện, menu, bảng phiếu: `ThemMonUI`, `QuanLyQuanAnUI` | `cd buoi08 && javac -d out src/model/*.java src/ui/*.java src/test/*.java && java -cp out test.TestQuanLyQuanAnUI` |
| 9 | `buoi09/src/` | Giao diện nâng cao: cây, bảng, hộp thoại xác nhận, chọn tệp | `cd buoi09 && javac -d out src/model/*.java src/ui/*.java src/test/*.java && java -cp out test.TestQuanLyQuanAnUI` |
| 10 | `buoi10/` | JDBC trên SQLite + JUnit 5: `KetNoi`, `KhoCSDL`, `BaoCao`, `HoaDon`, các lớp test | `cd buoi10 && javac -encoding UTF-8 -cp "lib/*" -d out src/model/*.java src/ui/*.java src/test/*.java && java -cp "out:lib/*" test.TestQuanLyQuanAnUI` |
| 11 | `buoi11/` | JDBC nâng cao: `KhoBan`, `KhoDongMon`, `TestDoc`, `TestKhoBan` | `cd buoi11 && javac -encoding UTF-8 -cp "lib/*" -d out src/model/*.java src/ui/*.java src/test/*.java && java -cp "out:lib/*" test.TestDoc` |

Trên Windows, dấu `:` ngăn cách đường dẫn classpath đổi thành `;` (ví dụ `-cp "out;lib/*"`).

## Buổi 10 — chạy thêm các lớp trong phiếu

Từ trong `buoi10/` (sau khi đã biên dịch như bảng trên):

```
java -cp "out:lib/*" test.TestBaoCao
java -cp "out:lib/*" model.KetNoi
java -jar lib/junit-platform-console-standalone-1.10.2.jar execute \
     --class-path "out:lib/sqlite-jdbc-3.46.1.3.jar" \
     --select-class test.TestBaoCao --select-class test.TestMayTinh \
     --select-class test.TestPhieu --select-class test.TestPhieuGoiMon \
     --select-class test.TestTinhTien
```

## Buổi 11 — chạy thêm

Từ trong `buoi11/`:

```
java -cp "out:lib/*" test.TestDoc
java -jar lib/junit-platform-console-standalone-1.10.2.jar execute \
     --class-path "out:lib/sqlite-jdbc-3.46.1.3.jar" \
     --select-class test.TestKhoBan
```

Chú ý: các bài dùng `quanan.db` chạy **tại thư mục buổi** (nơi có tệp `quanan.db`); `TestKhoBan`
tự chép CSDL sang tệp tạm nên không làm thay đổi `quanan.db` trong repo.

## Kiểm chạy (23/12/2026)

Toàn bộ thư mục được biên dịch bằng `javac --release 21` và chạy thật trên JDK 21 (Ubuntu, có Xvfb
cho các chương trình Swing): **62/62 ca PASS** — 28 chương trình buổi 1–2 chạy với dữ liệu nhập
mẫu; 6 trạng thái buổi 3 và `TestApp` buổi 4–6 chạy in kết quả không lỗi; buổi 7–11 mở cửa sổ Swing
8 giây không ném lỗi (hoặc thoát sạch); `model.KetNoi`, `test.TestDoc` chạy đúng; JUnit buổi 10
**18/18 test**, buổi 11 **3/3 test** đều xanh.
