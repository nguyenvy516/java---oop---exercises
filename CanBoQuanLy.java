package chuong7;

public class CanBoQuanLy extends NhanVien implements QuanLy{
    public CanBoQuanLy(String ten, double heso){
        super(ten, heso);
    }
    @Override
    public double tinhHoaHong(){
        return GiamDoc.getLoiNhuanCongTy() * 0.002;
    }
    @Override
    public double tinhLuong(){
        return super.tinhLuong() + tinhHoaHong();
    }
    @Override 
    public void inTTin(){
        System.out.println("Can bo quan ly: " + getTenNhanVien() + ", luong co ban: " + getLuongCoBan() + ", he so luong: " + getHeSoLuong()  + ", hoa hong: " + tinhHoaHong()+ ", tong luong: " + tinhLuong());
    }
}
