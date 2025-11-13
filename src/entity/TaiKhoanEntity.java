/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package entity;


public class TaiKhoanEntity {
private int id ; 
private String tenDangNhap , matKhau , tenHienThi , soTaiKhoan , tenNganHang;
private float soDuTaiKhoan ;

    public TaiKhoanEntity(String tenDangNhap, String matKhau, String tenHienThi, String soTaiKhoan, String tenNganHang) {
        this.tenDangNhap = tenDangNhap;
        this.matKhau = matKhau;
        this.tenHienThi = tenHienThi;
        this.soTaiKhoan = soTaiKhoan;
        this.tenNganHang = tenNganHang;
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTenDangNhap() {
        return tenDangNhap;
    }

    public void setTenDangNhap(String tenDangNhap) {
        this.tenDangNhap = tenDangNhap;
    }

    public String getMatKhau() {
        return matKhau;
    }

    public void setMatKhau(String matKhau) {
        this.matKhau = matKhau;
    }

    public String getTenHienThi() {
        return tenHienThi;
    }

    public void setTenHienThi(String tenHienThi) {
        this.tenHienThi = tenHienThi;
    }

    public String getSoTaiKhoan() {
        return soTaiKhoan;
    }

    public void setSoTaiKhoan(String soTaiKhoan) {
        this.soTaiKhoan = soTaiKhoan;
    }

    public String getTenNganHang() {
        return tenNganHang;
    }

    public void setTenNganHang(String tenNganHang) {
        this.tenNganHang = tenNganHang;
    }

    public float getSoDuTaiKhoan() {
        return soDuTaiKhoan;
    }

    public void setSoDuTaiKhoan(float soDuTaiKhoan) {
        this.soDuTaiKhoan = soDuTaiKhoan;
    }

    public TaiKhoanEntity(int id, String tenDangNhap, String matKhau, String tenHienThi, String soTaiKhoan, String tenNganHang, float soDuTaiKhoan) {
        this.id = id;
        this.tenDangNhap = tenDangNhap;
        this.matKhau = matKhau;
        this.tenHienThi = tenHienThi;
        this.soTaiKhoan = soTaiKhoan;
        this.tenNganHang = tenNganHang;
        this.soDuTaiKhoan = soDuTaiKhoan;
    }

    public TaiKhoanEntity() {
    }
}
