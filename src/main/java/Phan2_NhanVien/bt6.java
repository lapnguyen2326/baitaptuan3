/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Phan2_NhanVien;

/**
 *
 * @author TRUNG LAP
 */
import java.io.*;
import java.util.*;

public class bt6 {
    public static void main(String[] args) {
        List<NhanVien> danhSach;

        // Đọc danh sách từ file nhanvien.dat
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("nhanvien.dat"))) {
            danhSach = (List<NhanVien>) ois.readObject();

            // In thông tin ra màn hình
            System.out.println("Danh sach nhan vien doc trong file:");
            for (NhanVien nv : danhSach) {
                System.out.println(nv);
            }
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Loi doc file: " + e.getMessage());
        }
    }
}
