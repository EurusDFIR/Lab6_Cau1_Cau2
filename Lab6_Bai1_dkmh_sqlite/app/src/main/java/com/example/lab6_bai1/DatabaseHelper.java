package com.example.lab6_bai1;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "DangKyNhomDeTai.db";
    private static final int DATABASE_VERSION = 2;

    // Bảng ThanhVien
    private static final String TABLE_THANH_VIEN = "ThanhVien";
    private static final String COL_TV_MA = "MaTV";
    private static final String COL_TV_TEN = "TenTV";

    // Bảng Nhom
    private static final String TABLE_NHOM = "Nhom";
    private static final String COL_NHOM_MA = "MaNhom";
    private static final String COL_NHOM_TEN = "TenNhom";

    // Bảng DangKy
    private static final String TABLE_DANG_KY = "DangKy";
    private static final String COL_DK_ID = "ID";
    private static final String COL_DK_MA_TV = "MaTV";
    private static final String COL_DK_MA_NHOM = "MaNhom";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Tạo bảng ThanhVien
        String createTableThanhVien = "CREATE TABLE " + TABLE_THANH_VIEN + " (" +
                COL_TV_MA + " TEXT PRIMARY KEY, " +
                COL_TV_TEN + " TEXT)";
        db.execSQL(createTableThanhVien);

        // Tạo bảng Nhom
        String createTableNhom = "CREATE TABLE " + TABLE_NHOM + " (" +
                COL_NHOM_MA + " TEXT PRIMARY KEY, " +
                COL_NHOM_TEN + " TEXT)";
        db.execSQL(createTableNhom);

        // Tạo bảng DangKy
        String createTableDangKy = "CREATE TABLE " + TABLE_DANG_KY + " (" +
                COL_DK_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_DK_MA_TV + " TEXT, " +
                COL_DK_MA_NHOM + " TEXT, " +
                "FOREIGN KEY(" + COL_DK_MA_TV + ") REFERENCES " + TABLE_THANH_VIEN + "(" + COL_TV_MA + "), " +
                "FOREIGN KEY(" + COL_DK_MA_NHOM + ") REFERENCES " + TABLE_NHOM + "(" + COL_NHOM_MA + "))";
        db.execSQL(createTableDangKy);

        // Thêm dữ liệu mẫu
        insertSampleData(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_DANG_KY);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NHOM);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_THANH_VIEN);
        onCreate(db);
    }

    private void insertSampleData(SQLiteDatabase db) {
        // Thêm thành viên mẫu - Nhóm 1
        insertThanhVien(db, "2224801", "Trịnh Minh Hiếu");
        insertThanhVien(db, "2224802", "Ngô Quang Hiếu");
        insertThanhVien(db, "2224803", "Nguyễn Trọng Lâm");
        insertThanhVien(db, "2224804", "Nguyễn Thanh Liêm");

        // Nhóm 2
        insertThanhVien(db, "2224805", "Huỳnh Văn Khá");
        insertThanhVien(db, "2224806", "Nguyễn Chung Hiếu");
        insertThanhVien(db, "2224807", "Mộng Thị Tuyết Mai");

        // Nhóm 4
        insertThanhVien(db, "2124801", "Nguyễn Huy Hoàng");
        insertThanhVien(db, "2224808", "Nguyễn Quốc Tường");
        insertThanhVien(db, "2224809", "Phong Nhật Huy");
        insertThanhVien(db, "2224810", "Trần Xuân Thịnh");

        // Nhóm 5
        insertThanhVien(db, "2224811", "Nguyễn Văn Hùng");

        // Nhóm 6
        insertThanhVien(db, "2224812", "Nguyễn Đức Quang Huy");
        insertThanhVien(db, "2224813", "Đỗ Nhật Minh");
        insertThanhVien(db, "2224814", "Vũ Văn Đạt");
        insertThanhVien(db, "2224815", "Trần Đại Nghĩa");

        // Nhóm 7
        insertThanhVien(db, "2224816", "Huỳnh Văn Sang");

        // Thêm nhóm mẫu với đề tài
        insertNhom(db, "1", "Xây dựng ứng dụng android quản lý chi tiêu cá nhân");
        insertNhom(db, "2", "Xây dựng ứng dụng android về giải pháp cho sức khỏe SmartDiet");
        insertNhom(db, "3", "Xây dựng ứng dụng Android học từ vựng tiếng anh");
        insertNhom(db, "4", "Xây dựng ứng dụng Android quản lý nhà hàng");
        insertNhom(db, "5", "Xây dựng ứng dụng android quản lý bán cà phê");
        insertNhom(db, "6", "Xây dựng ứng dụng android bán thời trang");
        insertNhom(db, "7", "Xây dựng ứng dụng Android quản lý ghi chú cá nhân");

        // Đăng ký sẵn các thành viên vào nhóm
        // Nhóm 1
        dangKyNhomTrucTiep(db, "2224801", "1"); // Trịnh Minh Hiếu
        dangKyNhomTrucTiep(db, "2224802", "1"); // Ngô Quang Hiếu
        dangKyNhomTrucTiep(db, "2224803", "1"); // Nguyễn Trọng Lâm
        dangKyNhomTrucTiep(db, "2224804", "1"); // Nguyễn Thanh Liêm

        // Nhóm 2
        dangKyNhomTrucTiep(db, "2224805", "2"); // Huỳnh Văn Khá
        dangKyNhomTrucTiep(db, "2224806", "2"); // Nguyễn Chung Hiếu
        dangKyNhomTrucTiep(db, "2224807", "2"); // Mộng Thị Tuyết Mai

        // Nhóm 4
        dangKyNhomTrucTiep(db, "2124801", "4"); // Nguyễn Huy Hoàng
        dangKyNhomTrucTiep(db, "2224808", "4"); // Nguyễn Quốc Tường
        dangKyNhomTrucTiep(db, "2224809", "4"); // Phong Nhật Huy
        dangKyNhomTrucTiep(db, "2224810", "4"); // Trần Xuân Thịnh

        // Nhóm 5
        dangKyNhomTrucTiep(db, "2224811", "5"); // Nguyễn Văn Hùng

        // Nhóm 6
        dangKyNhomTrucTiep(db, "2224812", "6"); // Nguyễn Đức Quang Huy
        dangKyNhomTrucTiep(db, "2224813", "6"); // Đỗ Nhật Minh
        dangKyNhomTrucTiep(db, "2224814", "6"); // Vũ Văn Đạt
        dangKyNhomTrucTiep(db, "2224815", "6"); // Trần Đại Nghĩa

        // Nhóm 7
        dangKyNhomTrucTiep(db, "2224816", "7"); // Huỳnh Văn Sang
    }

    private void dangKyNhomTrucTiep(SQLiteDatabase db, String maTV, String maNhom) {
        ContentValues values = new ContentValues();
        values.put(COL_DK_MA_TV, maTV);
        values.put(COL_DK_MA_NHOM, maNhom);
        db.insert(TABLE_DANG_KY, null, values);
    }

    private void insertThanhVien(SQLiteDatabase db, String ma, String ten) {
        ContentValues values = new ContentValues();
        values.put(COL_TV_MA, ma);
        values.put(COL_TV_TEN, ten);
        db.insert(TABLE_THANH_VIEN, null, values);
    }

    private void insertNhom(SQLiteDatabase db, String ma, String ten) {
        ContentValues values = new ContentValues();
        values.put(COL_NHOM_MA, ma);
        values.put(COL_NHOM_TEN, ten);
        db.insert(TABLE_NHOM, null, values);
    }

    // Lấy danh sách tất cả thành viên
    public List<ThanhVien> getAllThanhVien() {
        List<ThanhVien> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_THANH_VIEN, null);

        if (cursor.moveToFirst()) {
            do {
                ThanhVien tv = new ThanhVien(
                        cursor.getString(0),
                        cursor.getString(1));
                list.add(tv);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return list;
    }

    // Lấy danh sách tất cả nhóm
    public List<Nhom> getAllNhom() {
        List<Nhom> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_NHOM, null);

        if (cursor.moveToFirst()) {
            do {
                Nhom nhom = new Nhom(
                        cursor.getString(0),
                        cursor.getString(1));
                list.add(nhom);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return list;
    }

    // Đăng ký thành viên vào nhóm
    public boolean dangKyNhom(String maTV, String maNhom) {
        // Kiểm tra xem thành viên đã đăng ký nhóm nào chưa
        if (checkDaDangKy(maTV)) {
            return false; // Đã đăng ký rồi
        }

        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_DK_MA_TV, maTV);
        values.put(COL_DK_MA_NHOM, maNhom);
        long result = db.insert(TABLE_DANG_KY, null, values);
        return result != -1;
    }

    // Kiểm tra thành viên đã đăng ký chưa
    public boolean checkDaDangKy(String maTV) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_DANG_KY +
                " WHERE " + COL_DK_MA_TV + " = ?", new String[] { maTV });
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }

    // Lấy thông tin nhóm đã đăng ký của thành viên
    public String getNhomDaDangKy(String maTV) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT n." + COL_NHOM_TEN + " FROM " + TABLE_NHOM + " n " +
                        "INNER JOIN " + TABLE_DANG_KY + " dk ON n." + COL_NHOM_MA + " = dk." + COL_DK_MA_NHOM +
                        " WHERE dk." + COL_DK_MA_TV + " = ?",
                new String[] { maTV });

        String tenNhom = null;
        if (cursor.moveToFirst()) {
            tenNhom = cursor.getString(0);
        }
        cursor.close();
        return tenNhom;
    }

    // Hủy đăng ký
    public boolean huyDangKy(String maTV) {
        SQLiteDatabase db = this.getWritableDatabase();
        int result = db.delete(TABLE_DANG_KY, COL_DK_MA_TV + " = ?", new String[] { maTV });
        return result > 0;
    }

    // Lấy danh sách thành viên theo nhóm
    public List<ThanhVien> getThanhVienTheoNhom(String maNhom) {
        List<ThanhVien> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT tv." + COL_TV_MA + ", tv." + COL_TV_TEN +
                        " FROM " + TABLE_THANH_VIEN + " tv " +
                        "INNER JOIN " + TABLE_DANG_KY + " dk ON tv." + COL_TV_MA + " = dk." + COL_DK_MA_TV +
                        " WHERE dk." + COL_DK_MA_NHOM + " = ?",
                new String[] { maNhom });

        if (cursor.moveToFirst()) {
            do {
                ThanhVien tv = new ThanhVien(
                        cursor.getString(0),
                        cursor.getString(1));
                list.add(tv);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return list;
    }
}
