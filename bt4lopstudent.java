package chuong2;

import java.util.Scanner;

public class bt4lopstudent {
    String hoTen;
    float diemToan;
    float diemHoa;

    public bt4lopstudent(String hoTen, float diemToan, float diemHoa) {
        this.hoTen = hoTen;
        this.diemToan = diemToan;
        this.diemHoa = diemHoa;
    }

    public void diemTrungbinh() {
        float diemTB = (diemToan + diemHoa) / 2;
        System.out.println("Diem trung binh: " + diemTB);
    }

    // public void hienthi() {
    //     System.out.println("Ho ten: " + hoTen);
    //     System.out.println("Diem Toan: " + diemToan);
    //     System.out.println("Diem Hoa: " + diemHoa);
    // }
    //mình đã có hàm nhập trong main thì không cần thêm khai báo hiển thị nữa

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap ho ten: ");
        String hoTen = sc.nextLine();

        System.out.print("Nhap diem Toan: ");
        float diemToan = sc.nextFloat();

        System.out.print("Nhap diem Hoa: ");
        float diemHoa = sc.nextFloat();

        bt4lopstudent student = new bt4lopstudent(hoTen, diemToan, diemHoa);
        // student.hienthi(); 
        student.diemTrungbinh();
    }
}
