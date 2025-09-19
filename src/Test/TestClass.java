package Test;

import Class.KhachSan;
import java.util.Scanner;

public class TestClass {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        KhachSan ks = new KhachSan();
        ks.nhapDanhSachKhachTro(sc);
        ks.hienThiDanhSachKhachTro();
        System.out.print("Nhap CMND can tinh tien: ");
        int cmnd = sc.nextInt();
        double tien = ks.tinhTien(cmnd);
        if (tien == 0) {
            System.out.println("Khong tim thay khach tro voi CMND tren!");
        } else {
            System.out.printf("So tien phai tra: %.2f\n", tien);
        }
        sc.close();
    }

}
