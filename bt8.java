package chuong2;

public class bt8 {

    String ten;
    double gia;
    double giamGia;

    // Ham tao 3 tham so
    bt8(String ten, double gia, double giamGia) {
        this.ten = ten;
        this.gia = gia;
        this.giamGia = giamGia;
    }

    // Ham tao 2 tham so, mac dinh khong giam gia
    bt8(String ten, double gia) {
        this(ten, gia, 0);
    }

    // Phuong thuc tinh thue thu nhap
    private double getThueThuNhap() {
        return gia * 0.1;
    }

    // Phuong thuc xuat thong tin
    public void xuat() {
        System.out.println("Ten san pham: " + ten);
        System.out.println("Gia: " + gia);
        System.out.println("Giam gia: " + giamGia);
        System.out.println("Thue thu nhap: " + getThueThuNhap());
    }

    public static void main(String[] args) {

        bt8 sp1 = new bt8("Chuot may tinh", 500000, 50000);

        bt8 sp2 = new bt8("Ban phim", 800000);

        System.out.println("Thong tin san pham 1:");
        sp1.xuat();

        System.out.println("\nThong tin san pham 2:");
        sp2.xuat();
    }
}


