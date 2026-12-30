package chuong2;

import java.util.Scanner;

public class bt2nhapthongtin {  //B1: Khai báo thuộc tính
    String hoTen;
    int cccd;

    public bt2nhapthongtin(String hoten, int cccd) { //B2: Tạo hàm tạo
        this.hoTen = hoten;
        this.cccd = cccd;
    }

    public void nhap() { //Hàm nhập
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap ho ten: ");
        hoTen = sc.nextLine();
        System.out.print("Nhap CCCD: ");
        cccd = sc.nextInt();
    }

    public void hienthi() { //Hàm xuất
        System.out.println("Ho ten: " + hoTen);
        System.out.println("CCCD: " + cccd);
    }

    public static void main(String[] args) {
        bt2nhapthongtin sv = new bt2nhapthongtin("Tran Huy", 123456789);
        sv.nhap();
        sv.hienthi();
    }
}
