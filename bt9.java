package chuong2;

public class bt9 {

    private String ten;
    private double gia;
    private double giamGia;

    public String getTen() {
        return ten;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public double getGia() {
        return gia;
    }

    public void setGia(double gia) {
        this.gia = gia;
    }

    public double getGiamGia() {
        return giamGia;
    }

    public void setGiamGia(double giamGia) {
        this.giamGia = giamGia;
    }

    public static void main(String[] args) {

        bt9 sp1 = new bt9();

        sp1.setTen("sp Huy");
        sp1.setGia(500000);
        sp1.setGiamGia(50000);

        System.out.println("Ten san pham: " + sp1.getTen());
        System.out.println("Gia: " + sp1.getGia());
        System.out.println("Giam gia: " + sp1.getGiamGia());
    }
}
 
