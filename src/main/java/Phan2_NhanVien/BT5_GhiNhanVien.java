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
public class BT5_GhiNhanVien {
     public static void main(String[] args) {
        // Tạo danh sách nhân viên
        List<NhanVien> danhSach = new ArrayList<>();
        danhSach.add(new NhanVien("NV01", "Nguyen Hung Cuong", 25));
        danhSach.add(new NhanVien("NV02", "Tran Chi Tam", 30));
        danhSach.add(new NhanVien("NV03", "Le Quoc Trong", 28));

        // Ghi danh sách vào file nhanvien.dat
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("nhanvien.dat"))) {
            oos.writeObject(danhSach);
            System.out.println("Da ghi danh sach nhan vien vao file nhanvien.dat");
        } catch (IOException e) {
            System.out.println("Loi ghi file: " + e.getMessage());
        }
    }
}
