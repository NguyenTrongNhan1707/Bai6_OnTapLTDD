package Class;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.ZoneId;
import java.util.Date;
import java.util.Scanner;

public class Nguoi {

    private String hoTen125;
    private Date ngaySinh125;
    private int CMND125;

    public Nguoi() {
    }
    public Nguoi(String hoTen125, Date ngaySinh125, int CMND125) {
        this.hoTen125 = hoTen125;
        this.ngaySinh125 = ngaySinh125;
        this.CMND125 = CMND125;
    }
    public String getHoTen125() {
        return hoTen125;
    }
    public void setHoTen125(String hoTen125) {
        this.hoTen125 = hoTen125;
    }
    public Date getNgaySinh125() {
        return ngaySinh125;
    }
    public void setNgaySinh125(Date ngaySinh125) {
        this.ngaySinh125 = ngaySinh125;
    }
    public int getCMND125() {
        return CMND125;
    }
    public void setCMND125(int CMND125) {
        this.CMND125 = CMND125;
    }

    public void nhap(Scanner sc) {
        System.out.print("Nhap ho ten: ");
        this.hoTen125 = sc.nextLine();
        while (true) {
            try {
                System.out.print("Nhap ngay sinh (dd/MM/yyyy): ");
                String dateStr = sc.nextLine();
                SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
                sdf.setLenient(false);
                this.ngaySinh125 = sdf.parse(dateStr);
                break;
            } catch (ParseException e) {
                System.out.println("Loi: Ngay khong hop le, vui long nhap lai!");
            }
        }
        System.out.print("Nhap CMND: ");
        this.CMND125 = sc.nextInt();
    }

    public void hienThi() {
        System.out.printf("Ho ten: %s      ", this.hoTen125);
        System.out.printf("Ngay sinh: %s    ", this.ngaySinh125.toInstant().atZone(ZoneId.systemDefault()).toLocalDate().toString());
        System.out.printf("CMND: %d     ", this.CMND125);
    }

}
