public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao()
    {
        loaiSach=2;
    }

    public SachThamKhao(String maSach,String tenSach,String tacGia,String nhaXuatBan,int namXuatBan,int soLuong,double donGia,double thue)
    {
        super(maSach,tenSach,tacGia,nhaXuatBan,namXuatBan,soLuong,donGia);
        this.thue=thue;
        loaiSach=2;
        tinhThanhTien();
    }

    public double getthue(){return thue;}
    public void setthue(double thue){this.thue=thue;}

    @Override
    public double tinhThanhTien()
    {
        thanhTien=soLuong*donGia+thue;
        return thanhTien;
    }

    @Override
    public void nhap()
    {
        super.nhap();
        System.out.print("Thue: ");
        thue=Double.parseDouble(sc.nextLine());
        tinhThanhTien();
    }

    @Override
    public String toString()
    {
        return "Sach tham khao |"+super.toString()+" | Thue: "+thue+" | Thanh tien: "+thanhTien;
    }
}
