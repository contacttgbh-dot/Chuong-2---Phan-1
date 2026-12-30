package chuong2;

import java.util.Scanner;

public class bt7 {
   String tenSP;
   double giaSP;
   String maSP;

    public bt7(String tenSP, double giaSP, String maSP) {
         this.tenSP = tenSP;
         this.giaSP = giaSP;
         this.maSP = maSP;
    }

    public void hienthi() {
        System.out.println("Ten san pham: " + tenSP);
        System.out.println("Gia san pham: " + giaSP);
        System.out.println("Ma san pham: " + maSP);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap ten san pham: ");
        String tenSP = sc.nextLine();

        System.out.print("Nhap gia san pham: ");
        double giaSP = sc.nextDouble();
        sc.nextLine(); 

        System.out.print("Nhap ma san pham: ");
        String maSP = sc.nextLine();

        bt7 sp = new bt7(tenSP, giaSP, maSP);
        sp.hienthi();
    }
}
