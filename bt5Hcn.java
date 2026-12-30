package chuong2;

import java.util.Scanner;

public class bt5Hcn {
    int chieuDai;
    int chieuRong;

    public bt5Hcn(int chieuDai, int chieuRong) {
        this.chieuDai = chieuDai;
        this.chieuRong = chieuRong;
    }

    public int tinhDienTich() {
        return chieuDai * chieuRong;
    }

    public static void main(String[] args) {
        bt5Hcn hcn = new bt5Hcn(0, 0);
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap chieu dai: ");
        int chieuDai = sc.nextInt();

        System.out.print("Nhap chieu rong: ");
        int chieuRong = sc.nextInt();

        hcn = new bt5Hcn(chieuDai, chieuRong);
        System.out.println("Dien tich hinh chu nhat: " + hcn.tinhDienTich());
    }
}