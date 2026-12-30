package chuong2;

public class bt3tinhtong  {
    int x;
    int y;
    int tong;

    public void nhap(int a, int b) {
        x = a;
        y = b;
    }

    public void tinhTong() {
        tong = x + y;
    }

    public void hienthi() {
        System.out.println("Tong: " + tong);
    }

    public static void main(String[] args) {
        bt3tinhtong bt = new bt3tinhtong();
        bt.nhap(5, 10);
        bt.tinhTong();
        bt.hienthi();
    }
}
