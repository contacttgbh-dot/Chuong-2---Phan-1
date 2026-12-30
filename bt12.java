package chuong2;

public class bt12 {
    private double chieuDai = 1.0;
    private double chieuRong = 1.0;
public bt12() {
}

public bt12 (double chieuDai, double chieuRong) {
    setChieuDai(chieuDai);
    setChieuRong(chieuRong);
}

public double getChieuDai(){
    return chieuDai;
}
public void setChieuDai(double chieuDai){
    if(chieuDai>0) {
        this.chieuDai = chieuDai;
    } else {
        System.out.println("Chieu dai phai lon hon 0 ");
    }
}
public void setChieuRong(double chieuRong){
    if(chieuRong>0){
        this.chieuRong = chieuRong;
    } else {
        System.out.println("Chieu rong phai lon hon 0 ");
    }
}
public double tinhChuVi(){
    return (chieuDai+chieuRong)*2;
}
public double tinhDienTich(){
    return chieuDai*chieuRong;
}
public boolean kiemTraHinhVuong(){
    return chieuDai==chieuRong;
}
}
public void main (String [] args){
    bt12 hcn= new bt12();

    System.out.println("Hinh Chu Nhat La: ");
    System.out.println("Chieu dai: " +hcn.chieuDai);
    System.out.println("Chieu rong: " +hcn.chieuRong);
    System.out.println("Chu vi: " +hcn.tinhChuVi());
    System.out.println("Dien tich: " +hcn.tinhDienTich());
    System.out.println("La hinh vuong " +hcn.kiemTraHinhVuong());
}
}
