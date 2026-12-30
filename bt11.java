package chuong2;

public class bt11 {
    private String maSanpham;
    private String tenSanpham;
    private double donGia;
    private int soLuongTonKho;

public bt11(String maSanpham, String tenSanPham, double donGia, int soLuongTonKho) {
    this.maSanpham = maSanpham;
    this.tenSanpham = tenSanPham;
    setDonGia(donGia);
    setSoLuongTonKho(soLuongTonKho);
}
public String getMaSanPham () {
    return maSanpham; 
}
public void setMaSanPham(String maSanPham){
    this.maSanpham = maSanPham;
}
public String gettenSanPham() {
    return tenSanpham; 
}
public void settenSanPham(String tenSanPham){
    this.tenSanpham = tenSanPham;
}
public double getDonGia(){
    return donGia;
}
public void setDonGia(double donGia){
    if(donGia>0){
        this.donGia = donGia;
    }else {
        System.out.println("Don gia phai lon hon 0");
    }
}
public int getSoLuongTonKho(){
    return soLuongTonKho;
}
public void setSoLuongTonKho(int soLuongTonKho){
    if(soLuongTonKho >=0){
        this.soLuongTonKho = soLuongTonKho;
    }else {
        System.err.println("So luong ton kho la so duong");
    }
}
public double tinhTongGiaTriTonKho(){
    return donGia * soLuongTonKho;
}
public void banHang(int soLuongBan){
    if(soLuongBan <=0){
        System.out.println("So Luong Ban Phai Lon Hon 0");
    } else if (soLuongBan <= soLuongTonKho){
        soLuongTonKho = soLuongTonKho - soLuongBan;
        System.out.println("Ban hang thanh cong");
        System.out.println("So luong ton kho con lai: " +soLuongTonKho);
    } else {
        System.out.println("Het hang! Khong du so luong trong kho");
    }
}
public void hienThiThongTin(){
    System.out.println("Ma san pham: " +maSanpham);
    System.out.println("Ten san pham: " +tenSanpham);
    System.out.println("Don gia: " +donGia);
    System.out.println("So luong ton kho: " +soLuongTonKho);
    System.out.println("Tong gia tri ton kho: " +tinhTongGiaTriTonKho());
}
public static void main(String[] args) {

    bt11 sp = new bt11 ("SP11", "May dieu hoa", 20000000, 15);
    System.out.println("Thong tin san pham ");
    sp.hienThiThongTin();

    System.out.println("Ban hang");
    sp.banHang(2);

    System.out.println("Sau khi ban");
    sp.hienThiThongTin();

    System.out.println("Kiem tra het hang");
    sp.banHang(20);
}
}
