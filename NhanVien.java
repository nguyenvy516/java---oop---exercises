package chuong7;

public class NhanVien {
    protected String tenNhanVien;
    protected double heSoLuong;
    private static double luongCoBan;
    public final double LUONG_MAX = 100000000;
    public NhanVien(String ten, double heSo){
        tenNhanVien = ten;
        heSoLuong = heSo;
    }
    public void setTenNhanVien(String ten){
        tenNhanVien = ten;
    }
    public static void setLuongCoBan(double luong){
        luongCoBan = luong;
    }
    public void setHeSoLuong(double heSo){
        if(heSo > 0 && heSo * luongCoBan <= LUONG_MAX){
            heSoLuong = heSo;
        } else {
            System.out.println("He so luong khong hop le!");
        }
    }
    public String getTenNhanVien(){
        return tenNhanVien;
    }
    public double getHeSoLuong(){
        return heSoLuong;
    }
    public static double getLuongCoBan(){
        return luongCoBan;
    }
    public boolean tangHeSoLuong(double heSoTang){
        double heSoMoi = heSoLuong + heSoTang;
        if(heSoTang > 0 && heSoMoi * luongCoBan <= LUONG_MAX){
            heSoLuong = heSoMoi;
            return true;
        } else {
            System.out.println("Khong the tang them he so luong vi vuot qua gioi han!");
            return false;
        }
    }
    public double tinhLuong(){
        return heSoLuong * luongCoBan;
    }
    public void inTTin(){
        System.out.println("Nhan vien: " + getTenNhanVien() + ",luong co ban:" + getLuongCoBan() + ", he so luong: " + getHeSoLuong() + ", tong luong: " + tinhLuong() );
    }
}
