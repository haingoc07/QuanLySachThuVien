public class SachGiaoKhoa extends Sach {
    private int tinhTrang;  

    public SachGiaoKhoa()
    {
        loaiSach=1;
    }

    public SachGiaoKhoa(String maSach,String tenSach,String tacGia,String nhaXuatBan,int namXuatBan,int soLuong,double donGia,int tinhTrang)
    {
        super(maSach,tenSach,tacGia,nhaXuatBan,namXuatBan,soLuong,donGia);
        this.tinhTrang=tinhTrang;
        loaiSach=1;
        tinhThanhTien();
    }

    public int gettinhTrang(){return tinhTrang;}
    public void settinhTrang(int tinhTrang){this.tinhTrang=tinhTrang;}

    @Override
    public double tinhThanhTien()
    {
        if(tinhTrang==1)
            thanhTien=soLuong*donGia;
        else
            thanhTien=soLuong*donGia*0.5;
        return thanhTien;
    }

    @Override
    public void nhap()
    {
        super.nhap();
        System.out.print("Tinh trang (1: moi, 0: cu): ");
        tinhTrang=Integer.parseInt(sc.nextLine());
        tinhThanhTien();
    }

    @Override
    public String toString()
    {
        String tt="Cu";
        if(tinhTrang==1)
            tt="Moi";
        return "Sach giao khoa |"+super.toString()+" | Tinh trang: "+tt+" | Thanh tien: "+thanhTien;
    }
}
