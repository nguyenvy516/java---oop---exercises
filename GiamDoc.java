package chuong7;

public class GiamDoc extends NhanVien implements QuanLy {
    private double phuCap;
    public static double loiNhuanCongTy;
    public GiamDoc(String ten, double heso, double phucap){
        super(ten, heso);
        phuCap = phucap;
    }
    public void setPhuCap(double phucap){
        phuCap = phucap;
    }
    public static void setLoiNhuanCongTy(double loinhuan){
        loiNhuanCongTy = loinhuan;
    }
    public static double getLoiNhuanCongTy(){
        return loiNhuanCongTy;
    }
    @Override
    public double tinhHoaHong(){
        return loiNhuanCongTy * 0.05;
    }
    @Override
    public double tinhLuong(){
        return super.tinhLuong() + phuCap + tinhHoaHong();
    }
    @Override
    public void inTTin(){
        System.out.println("Giam doc: " + getTenNhanVien() + ", luong co ban: " + getLuongCoBan() 
        + ", he so luong: " + getHeSoLuong() + ", phu cap: " + phuCap + ", hoa hong: " + tinhHoaHong() + ", tong luong: " + tinhLuong());
    } 
}

