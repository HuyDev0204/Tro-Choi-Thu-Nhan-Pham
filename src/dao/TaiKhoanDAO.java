/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import entity.TaiKhoanEntity;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import utils.ConnectDB;

/**
 *
 */
public class TaiKhoanDAO {

    public TaiKhoanEntity login(String tenDangNhap, String matKhau) {
        try {
            Connection con = ConnectDB.getConnect();
            String sql = "select * from tai_khoan where tenDangNhap = ? and "
                    + "matKhau = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, tenDangNhap);
            ps.setString(2, matKhau);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("id");
                String TenDangNhap = rs.getString("tenDangNhap");
                String MatKhau = rs.getString("matKhau");
                String tenHienThi = rs.getNString("tenHienThi"); 
                int soDu = rs.getInt("soDu");
                String soTaiKhoan = rs.getString("soTaiKhoan");
                String tenNganHang = rs.getNString("tenNganHang"); 
                TaiKhoanEntity taiKhoan = new TaiKhoanEntity(id, TenDangNhap, MatKhau, tenHienThi, soTaiKhoan, tenNganHang, soDu);
                return taiKhoan ;
            }
            return null ;
        } catch (Exception e) {
            System.out.println("Error : " + e);
            return null;
        }
    }
    public void insert(TaiKhoanEntity tk){
        try {
            Connection con = ConnectDB.getConnect();
            String sql = "insert into tai_khoan (tenDangNhap, matKhau , tenHienThi,"
                    + " soTaiKhoan , tenNganHang) values (? , ? , ? , ? , ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, tk.getTenDangNhap());
            ps.setString(2, tk.getMatKhau());
            ps.setString(3, tk.getTenHienThi());
            ps.setString(4, tk.getSoTaiKhoan());
            ps.setString(5, tk.getTenNganHang());
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Loi : " + e);
        }
    }
    public boolean checkTen(String tenDangNhap) {
        try {
            Connection con = ConnectDB.getConnect();
            String sql = "select * from tai_khoan where tenDangNhap = ? ";
                    
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, tenDangNhap);
            
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
               return true ;
            }
            return false ;
        } catch (Exception e) {
            System.out.println("Error : " + e);
            return false;
        }
    }
}
