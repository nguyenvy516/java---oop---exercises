package chuong7;

public class Testb6 {
    public static void main(String[] args){
        NhanVien.setLuongCoBan(5000000);
        GiamDoc.setLoiNhuanCongTy(30000000);
        NhanVien[] ds = new NhanVien[3];
        ds[0] = new NhanVien("Tran Anh Tuan", 1.1);
        ds[1] = new GiamDoc("Le Thi Binh", 2.5, 500000);
        ds[2] = new CanBoQuanLy("Nguyen Thi Dieu Linh", 1.7);
        for(NhanVien nv : ds){
            nv.inTTin();
            System.out.println("------------------------------------------------------------------------------------------");
        }
    } 
}
