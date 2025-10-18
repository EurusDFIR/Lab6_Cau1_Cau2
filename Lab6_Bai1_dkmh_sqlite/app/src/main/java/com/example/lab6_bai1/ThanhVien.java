package com.example.lab6_bai1;

public class ThanhVien {
    private String maTV;
    private String tenTV;

    public ThanhVien(String maTV, String tenTV) {
        this.maTV = maTV;
        this.tenTV = tenTV;
    }

    public String getMaTV() {
        return maTV;
    }

    public void setMaTV(String maTV) {
        this.maTV = maTV;
    }

    public String getTenTV() {
        return tenTV;
    }

    public void setTenTV(String tenTV) {
        this.tenTV = tenTV;
    }

    @Override
    public String toString() {
        return tenTV;
    }
}
