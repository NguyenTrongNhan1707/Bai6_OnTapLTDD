package Class;

import java.util.Date;
import java.util.Scanner;

public class KhachTro extends Nguoi {

    private int soNgayTro125;
    private String loaiPhong125;
    private Double giaPhong125;

    public KhachTro(){
    }
    public KhachTro(String hoTen125, Date ngaySinh125, int CMND125, int soNgayTro125, String loaiPhong125, Double giaPhong125) {
        this.setHoTen125(hoTen125);
        this.setNgaySinh125(ngaySinh125);
        this.setCMND125(CMND125);
        this.soNgayTro125 = soNgayTro125;
        this.loaiPhong125 = loaiPhong125;
        this.giaPhong125 = giaPhong125;
    }
    public int getSoNgayTro125() {
        return soNgayTro125;
    }
    public void setSoNgayTro125(int soNgayTro125) {
        this.soNgayTro125 = soNgayTro125;
    }
    public String getLoaiPhong125() {
        return loaiPhong125;
    }
    public void setLoaiPhong125(String loaiPhong125) {
        this.loaiPhong125 = loaiPhong125;
    }
    public Double getGiaPhong125() {
        return giaPhong125;
    }
    public void setGiaPhong125(Double giaPhong125) {
        this.giaPhong125 = giaPhong125;
    }

    public void nhap(Scanner sc) {
        super.nhap(sc);
        System.out.print("Nhap so ngay tro: ");
        this.soNgayTro125 = sc.nextInt();
        sc.nextLine();
        System.out.print("Nhap loai phong: ");
        this.loaiPhong125 = sc.nextLine();
        System.out.print("Nhap gia phong: ");
        this.giaPhong125 = sc.nextDouble();
        sc.nextLine();
    }

    public void hienThi() {
        super.hienThi();
        System.out.printf("So ngay tro: %d    ", this.soNgayTro125);
        System.out.printf("Loai phong: %s    ", this.loaiPhong125);
        System.out.printf("Gia phong: %.2f\n", this.giaPhong125);
    }

}
