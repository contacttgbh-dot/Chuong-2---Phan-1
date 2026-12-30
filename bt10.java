package chuong2;

public class bt10 {

    private String maSinhVien;
    private String hoTen;
    private int tuoi;
    private double diemTrungBinh;

    public bt10() {
        maSinhVien = "";
        hoTen = "";
        tuoi = 20;
        diemTrungBinh = 0.0;
    }

    public bt10(String maSinhVien, String hoTen,
                    int tuoi, double diemTrungBinh) {
        this.maSinhVien = maSinhVien;
        this.hoTen = hoTen;
        setTuoi(tuoi);
        setDiemTrungBinh(diemTrungBinh);
    }

    public String getMaSinhVien() {
        return maSinhVien;
    }

    public void setMaSinhVien(String maSinhVien) {
        this.maSinhVien = maSinhVien;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public int getTuoi() {
        return tuoi;
    }

    public void setTuoi(int tuoi) {
        if (tuoi >= 18 && tuoi <= 100) {
            this.tuoi = tuoi;
        } else {
            System.out.println("Tuoi tu 18 den 100!");
        }
    }

    public double getDiemTrungBinh() {
        return diemTrungBinh;
    }

    public void setDiemTrungBinh(double diemTrungBinh) {
        if (diemTrungBinh >= 0.0 && diemTrungBinh <= 10.0) {
            this.diemTrungBinh = diemTrungBinh;
        } else {
            System.out.println("Diem 0 den 10!");
        }
    }

    public String xepLoaiHocLuc() {
        if (diemTrungBinh >= 8.0) {
            return "Gioi";
        } else if (diemTrungBinh >= 6.5) {
            return "Kha";
        } else if (diemTrungBinh >= 5.0) {
            return "Trung binh";
        } else {
            return "Yeu";
        }
    }

    public void xuat() {
        System.out.println("Ma sinh vien: " + maSinhVien);
        System.out.println("Ho ten: " + hoTen);
        System.out.println("Tuoi: " + tuoi);
        System.out.println("Diem trung binh: " + diemTrungBinh);
        System.out.println("Hoc luc: " + xepLoaiHocLuc());
    }

    public static void main(String[] args) {
        bt10 sv1 = new bt10(
            "1", "Huy1", 20, 8.5
        );

        bt10 sv2 = new bt10(
            "SV002", "Huy2", 19, 6.0
        );

        System.out.println("THONG TIN SV 1:");
        sv1.xuat();

        System.out.println("\nTHONG TIN SV 2:");
        sv2.xuat();
    }
}

