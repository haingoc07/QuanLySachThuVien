import java.util.Scanner;
public abstract class Sach implements ITinhTien {
    protected String maSach;
    protected String tenSach;
    protected String tacGia;
    protected String nhaXuatBan;
    protected int namXuatBan;
    protected int soLuong;
    protected double donGia;
    protected double thanhTien;
    protected int loaiSach;  

    protected static Scanner sc = new Scanner(System.in);

    public Sach(){}

    public Sach(String maSach,String tenSach,String tacGia,String nhaXuatBan,int namXuatBan,int soLuong,double donGia)
    {
        this.maSach=maSach;
        this.tenSach=tenSach;
        this.tacGia=tacGia;
        this.nhaXuatBan=nhaXuatBan;
        setnamXuatBan(namXuatBan);
        setsoLuong(soLuong);
        setdonGia(donGia);
    }


    public String getmaSach(){return maSach;}
    public void setmaSach(String maSach){this.maSach=maSach;}

    public String gettenSach(){return tenSach;}
    public void settenSach(String tenSach){this.tenSach=tenSach;}

    public String gettacGia(){return tacGia;}
    public void settacGia(String tacGia){this.tacGia=tacGia;}

    public String getnhaXuatBan(){return nhaXuatBan;}
    public void setnhaXuatBan(String nhaXuatBan){this.nhaXuatBan=nhaXuatBan;}

    public int getnamXuatBan(){return namXuatBan;}

    public void setnamXuatBan(int namXuatBan)
    {
        if(namXuatBan<=0 || namXuatBan>2026)
            throw new IllegalArgumentException("Nam xuat ban khong hop le");
        this.namXuatBan=namXuatBan;
    }

    public int getsoLuong(){return soLuong;}
    public void setsoLuong(int soLuong)
    {
        if(soLuong<0)
            throw new IllegalArgumentException("So luong khong hop le");
        this.soLuong=soLuong;
    }

    public double getdonGia(){return donGia;}
    public void setdonGia(double donGia)
    {
        if(donGia<0)
            throw new IllegalArgumentException("Don gia khong hop le (phai >= 0)");
        this.donGia=donGia;
    }
    public double getthanhTien(){return thanhTien;}
    public void setthanhTien(double thanhTien){this.thanhTien=thanhTien;}

    public int getloaiSach(){return loaiSach;}

    public abstract double tinhThanhTien();

    public void nhap()
    {
        System.out.print("Ma sach: ");
        maSach=sc.nextLine();
        System.out.print("Ten sach: ");
        tenSach=sc.nextLine();
        System.out.print("Tac gia: ");
        tacGia=sc.nextLine();
        System.out.print("Nha xuat ban: ");
        nhaXuatBan=sc.nextLine();
        System.out.print("Nam xuat ban: ");
        setnamXuatBan(Integer.parseInt(sc.nextLine()));
        System.out.print("So luong: ");
        setsoLuong(Integer.parseInt(sc.nextLine()));
        System.out.print("Don gia: ");
        setdonGia(Double.parseDouble(sc.nextLine()));
    }

    @Override
    public String toString()
    {
        return "Ma sach: "+maSach+" | Ten sach: "+tenSach+" | Tac gia: "+tacGia+" | NXB: "+nhaXuatBan+" | Nam XB: "+namXuatBan+" | So luong: "+soLuong+" | Don gia: "+donGia;
    }
}
