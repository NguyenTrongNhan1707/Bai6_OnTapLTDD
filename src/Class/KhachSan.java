package Class;

import java.util.ArrayList;
import java.util.Scanner;

public class KhachSan {

    private ArrayList<KhachTro> dsKhachTro125;

    public KhachSan() {
        this.dsKhachTro125 = new ArrayList<>();
    }
    public ArrayList<KhachTro> getDsKhachTro125() {
        return dsKhachTro125;
    }
    public void setDsKhachTro125(ArrayList<KhachTro> dsKhachTro125) {
        this.dsKhachTro125 = dsKhachTro125;
    }

    public void themKhachTro(KhachTro kt) {
        this.dsKhachTro125.add(kt);
    }

    public void nhapDanhSachKhachTro(Scanner sc) {
        KhachTro kt;
        System.out.print("Nhap so luong khach tro: ");
        int n = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < n; i++) {
            System.out.printf("Nhap thong tin khach tro thu %d:\n", i + 1);
            kt = new KhachTro();
            kt.nhap(sc);
            this.themKhachTro(kt);
        }
    }
    public void hienThiDanhSachKhachTro() {
        System.out.println("Danh sach khach tro:");
        for (KhachTro kt : this.dsKhachTro125) {
            System.out.println("-------------------------");
            kt.hienThi();
            System.out.println("-------------------------");
        }
    }

    public double tinhTien(int CMND125) {
        double tien = 0;
        for (KhachTro kt : this.dsKhachTro125) {
            if (kt.getCMND125() == CMND125) {
                tien = kt.getSoNgayTro125() * kt.getGiaPhong125();
                break;
            }
        }
        return tien;
    }
}
