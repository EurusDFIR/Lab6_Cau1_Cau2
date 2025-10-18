package com.example.lab6_bai1;

import android.app.AlertDialog;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private DatabaseHelper dbHelper;
    private ListView lvDanhSachThanhVien;
    private TextView tvNhomDuocChon, tvKetQua;
    private Button btnChonThanhVien, btnChonNhom, btnDangKy, btnHuyDangKy, btnThoat;

    private ArrayAdapter<ThanhVien> adapterThanhVien;
    private List<ThanhVien> danhSachThanhVien;

    private ThanhVien thanhVienDaChon = null;
    private Nhom nhomDaChon = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Khởi tạo database
        dbHelper = new DatabaseHelper(this);

        // Ánh xạ views
        lvDanhSachThanhVien = findViewById(R.id.lvDanhSachThanhVien);
        tvNhomDuocChon = findViewById(R.id.tvNhomDuocChon);
        tvKetQua = findViewById(R.id.tvKetQua);
        btnChonThanhVien = findViewById(R.id.btnChonThanhVien);
        btnChonNhom = findViewById(R.id.btnChonNhom);
        btnDangKy = findViewById(R.id.btnDangKy);
        btnHuyDangKy = findViewById(R.id.btnHuyDangKy);
        btnThoat = findViewById(R.id.btnThoat);

        // Khởi tạo adapter
        danhSachThanhVien = new ArrayList<>();
        adapterThanhVien = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, danhSachThanhVien);
        lvDanhSachThanhVien.setAdapter(adapterThanhVien);

        // Xử lý sự kiện nút Chọn Thành Viên
        btnChonThanhVien.setOnClickListener(v -> chonThanhVien());

        // Xử lý sự kiện nút Chọn Nhóm
        btnChonNhom.setOnClickListener(v -> chonNhom());

        // Xử lý sự kiện nút Đăng Ký
        btnDangKy.setOnClickListener(v -> dangKy());

        // Xử lý sự kiện nút Hủy Đăng Ký
        btnHuyDangKy.setOnClickListener(v -> huyDangKy());

        // Xử lý sự kiện nút Thoát
        btnThoat.setOnClickListener(v -> finish());
    }

    // Chọn thành viên để đăng ký
    private void chonThanhVien() {
        List<ThanhVien> allThanhVien = dbHelper.getAllThanhVien();
        String[] tenThanhVien = new String[allThanhVien.size()];
        for (int i = 0; i < allThanhVien.size(); i++) {
            tenThanhVien[i] = allThanhVien.get(i).getTenTV();
        }

        new AlertDialog.Builder(this)
                .setTitle("Chọn Thành Viên Để Đăng Ký")
                .setItems(tenThanhVien, (dialog, which) -> {
                    thanhVienDaChon = allThanhVien.get(which);

                    // Kiểm tra thành viên đã đăng ký chưa
                    if (dbHelper.checkDaDangKy(thanhVienDaChon.getMaTV())) {
                        String nhomDaDangKy = dbHelper.getNhomDaDangKy(thanhVienDaChon.getMaTV());
                        tvKetQua.setText("Kết quả đăng ký đề tài:\n" +
                                thanhVienDaChon.getTenTV() + " - " + nhomDaDangKy + " - Đã đăng ký");
                        Toast.makeText(this, thanhVienDaChon.getTenTV() +
                                " đã đăng ký: " + nhomDaDangKy, Toast.LENGTH_LONG).show();
                    } else {
                        tvKetQua.setText("Đã chọn: " + thanhVienDaChon.getTenTV() + " (Chưa đăng ký)");
                        Toast.makeText(this, "Đã chọn: " + thanhVienDaChon.getTenTV() +
                                "\nHãy chọn nhóm và nhấn ĐĂNG KÝ", Toast.LENGTH_SHORT).show();
                    }
                })
                .show();
    }

    // Chọn nhóm/đề tài
    private void chonNhom() {
        List<Nhom> allNhom = dbHelper.getAllNhom();
        String[] tenNhom = new String[allNhom.size()];
        for (int i = 0; i < allNhom.size(); i++) {
            tenNhom[i] = "Nhóm " + allNhom.get(i).getMaNhom() + ": " + allNhom.get(i).getTenNhom();
        }

        new AlertDialog.Builder(this)
                .setTitle("Chọn Đề Tài/Nhóm")
                .setItems(tenNhom, (dialog, which) -> {
                    nhomDaChon = allNhom.get(which);
                    tvNhomDuocChon.setText("Nhóm " + nhomDaChon.getMaNhom());

                    // Hiển thị danh sách thành viên ĐÃ ĐĂNG KÝ trong nhóm
                    hienThiThanhVienTheoNhom(nhomDaChon.getMaNhom());

                    List<ThanhVien> thanhVienTrongNhom = dbHelper.getThanhVienTheoNhom(nhomDaChon.getMaNhom());
                    String soThanhVien = thanhVienTrongNhom.size() + " thành viên";

                    Toast.makeText(this, "Đã chọn Nhóm " + nhomDaChon.getMaNhom() +
                            "\n" + soThanhVien + " đã đăng ký", Toast.LENGTH_SHORT).show();
                })
                .show();
    }

    // Hiển thị danh sách thành viên theo nhóm
    private void hienThiThanhVienTheoNhom(String maNhom) {
        danhSachThanhVien.clear();
        danhSachThanhVien.addAll(dbHelper.getThanhVienTheoNhom(maNhom));
        adapterThanhVien.notifyDataSetChanged();
    }

    // Đăng ký thành viên vào nhóm
    private void dangKy() {
        // Kiểm tra đã chọn thành viên chưa
        if (thanhVienDaChon == null) {
            Toast.makeText(this, "Vui lòng chọn thành viên trước!", Toast.LENGTH_SHORT).show();
            return;
        }

        // Kiểm tra đã chọn nhóm chưa
        if (nhomDaChon == null) {
            Toast.makeText(this, "Vui lòng chọn nhóm trước!", Toast.LENGTH_SHORT).show();
            return;
        }

        // Kiểm tra thành viên đã đăng ký nhóm nào chưa
        if (dbHelper.checkDaDangKy(thanhVienDaChon.getMaTV())) {
            String nhomDaDangKy = dbHelper.getNhomDaDangKy(thanhVienDaChon.getMaTV());
            new AlertDialog.Builder(this)
                    .setTitle("Thông báo")
                    .setMessage(thanhVienDaChon.getTenTV() + " đã đăng ký nhóm " + nhomDaDangKy
                            + "!\n\nBạn có muốn hủy và đăng ký lại?")
                    .setPositiveButton("Có", (dialog, which) -> {
                        // Hủy đăng ký cũ
                        dbHelper.huyDangKy(thanhVienDaChon.getMaTV());
                        // Đăng ký mới
                        if (dbHelper.dangKyNhom(thanhVienDaChon.getMaTV(), nhomDaChon.getMaNhom())) {
                            Toast.makeText(this, "Đăng ký thành công!", Toast.LENGTH_SHORT).show();
                            tvKetQua.setText("Kết quả đăng ký đề tài:\n" +
                                    thanhVienDaChon.getTenTV() + " - " + nhomDaChon.getTenNhom() + " - Đã tải Y");
                            hienThiThanhVienTheoNhom(nhomDaChon.getMaNhom());
                        }
                    })
                    .setNegativeButton("Không", null)
                    .show();
            return;
        }

        // Đăng ký mới
        if (dbHelper.dangKyNhom(thanhVienDaChon.getMaTV(), nhomDaChon.getMaNhom())) {
            Toast.makeText(this, "Đăng ký thành công!", Toast.LENGTH_SHORT).show();
            tvKetQua.setText("Kết quả đăng ký đề tài:\n" +
                    thanhVienDaChon.getTenTV() + " - " + nhomDaChon.getTenNhom() + " - Đã tải Y");
            hienThiThanhVienTheoNhom(nhomDaChon.getMaNhom());
        } else {
            Toast.makeText(this, "Đăng ký thất bại!", Toast.LENGTH_SHORT).show();
        }
    }

    // Hủy đăng ký
    private void huyDangKy() {
        // Kiểm tra đã chọn thành viên chưa
        if (thanhVienDaChon == null) {
            Toast.makeText(this, "Vui lòng chọn thành viên trước!", Toast.LENGTH_SHORT).show();
            return;
        }

        // Kiểm tra thành viên có đăng ký không
        if (!dbHelper.checkDaDangKy(thanhVienDaChon.getMaTV())) {
            Toast.makeText(this, thanhVienDaChon.getTenTV() + " chưa đăng ký nhóm nào!",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        // Xác nhận hủy đăng ký
        String nhomDaDangKy = dbHelper.getNhomDaDangKy(thanhVienDaChon.getMaTV());
        new AlertDialog.Builder(this)
                .setTitle("Xác nhận")
                .setMessage("Bạn có chắc muốn hủy đăng ký của " +
                        thanhVienDaChon.getTenTV() + " khỏi nhóm " + nhomDaDangKy + "?")
                .setPositiveButton("Có", (dialog, which) -> {
                    if (dbHelper.huyDangKy(thanhVienDaChon.getMaTV())) {
                        Toast.makeText(this, "Hủy đăng ký thành công!", Toast.LENGTH_SHORT).show();
                        tvKetQua.setText("Kết quả đăng ký đề tài:");

                        // Cập nhật lại danh sách nếu đang xem nhóm
                        if (nhomDaChon != null) {
                            hienThiThanhVienTheoNhom(nhomDaChon.getMaNhom());
                        }
                    } else {
                        Toast.makeText(this, "Hủy đăng ký thất bại!", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Không", null)
                .show();
    }
}