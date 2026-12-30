package chuong2;

public class bt1hienthigttoado{
    int x;
    int y;

    public bt1hienthigttoado(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void dichuyen(int dx, int dy) {
        x += dx;
        y += dy;
    }

    public void hienThi() {
        System.out.println("Toa do hien tai: (" + x + ", " + y + ")");
    }

    public static void main(String[] args) {
        bt1hienthigttoado point = new bt1hienthigttoado(0, 0);
        point.hienThi();
        point.dichuyen(5, 3);
        point.hienThi();
    }
}
