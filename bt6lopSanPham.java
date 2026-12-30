package chuong2;

import java.util.Scanner;

public class bt6lopSanPham { //B1 Khai báo thuộc tính
    String tenSP;
    double giaSP;
    double giamGia;
    double thuenhapkhau;

    //B2 Tạo constructor (đây là hàm constructor có tham số)
    public bt6lopSanPham(String tenSP, double giaSP, double giamGia, double thuenhapkhau) {
        this.tenSP = tenSP;
        this.giaSP = giaSP;
        this.giamGia = giamGia;
        this.thuenhapkhau = thuenhapkhau;
    }

    //B3 Viết phương thức hàm có liên quan
    double getThue() {
        return giaSP * 0.1;
    }

    //Hàm nhập
    public void nhap() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap ten san pham: ");
        tenSP = sc.nextLine();

        System.out.print("Nhap gia san pham: ");
        giaSP = sc.nextDouble();

        System.out.print("Nhap giam gia: ");
        giamGia = sc.nextDouble();

        System.out.print("Nhap thue nhap khau: ");
        thuenhapkhau = sc.nextDouble();
    }

    //Hàm xuất
    public void hienthi() {
        System.out.println("Ten san pham: " + tenSP);
        System.out.println("Gia san pham: " + giaSP);
        System.out.println("Giam gia: " + giamGia);
        System.out.println("Thue nhap khau: " + thuenhapkhau);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap ten san pham: ");
        String tenSP = sc.nextLine();

        System.out.print("Nhap gia san pham: ");
        double giaSP = sc.nextDouble();

        System.out.print("Nhap giam gia: ");
        double giamGia = sc.nextDouble();

        System.out.print("Nhap thue nhap khau: ");
        double thuenhapkhau = sc.nextDouble();

        bt6lopSanPham sp = new bt6lopSanPham(tenSP, giaSP, giamGia, thuenhapkhau);
        sp.hienthi();
    }
}
