import java.util.ArrayList;
import java.util.Scanner;
interface IThanhtien
{
    public double tinhThanhtien();
}
abstract class Sach implements IThanhtien
{
    private String maSach;
    private String tieuDe;
    private String tacGia;
    private int namXuatBan;
    private int ngay;
    private int thang;
    private int nam;
    protected double donGia;
    protected int soLuong;
    private String nhaXuatBan;
    protected double thanhTien;

    private static int currentYear = 2026;
    
     public String getMaSach() 
    {
        return maSach;
    }
    public void setMaSach(String maSach) 
    {
        this.maSach = maSach;
    }
    public String getTieuDe() 
    {
        return tieuDe;
    }
    public void setTieuDe(String tieuDe) 
    {
        this.tieuDe = tieuDe;
    }
    public String getTacGia() 
    {
        return tacGia;
    }
    public void setTacGia(String tacGia) 
    {
        this.tacGia = tacGia;
    }
    public int getNamXuatBan() 
    {
        return namXuatBan;
    }
     public void setNamXuatBan(int namXuatBan) 
    {
        if (namXuatBan > 0 && namXuatBan <= currentYear) 
            this.namXuatBan = namXuatBan;      
        else 
            System.out.println("Nam xuat ban " + namXuatBan + " khong hop le!");
    }
      public double getDonGia() 
    {
        return donGia;
    }
    public void setDonGia(double donGia) 
    {
        if (donGia > 0) 
            this.donGia = donGia; 
        else 
            System.out.println("Don gia " + donGia + " khong hop le!");
    }
    public int getSoLuong() 
    {
        return soLuong;
    }
    public void setSoLuong(int soLuong) 
    {
        if (soLuong >= 0) 
            this.soLuong = soLuong;
        else 
            System.out.println("So luong " + soLuong + " khong hop le!");
    }
    public double getThanhTien() 
    {
        return thanhTien;
    }

    public abstract int loaiSach();

    public void nhap() 
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap ma sach: ");
        setMaSach(sc.nextLine());
        System.out.print("Nhap tieu de: ");
        setTieuDe(sc.nextLine());
        System.out.print("Nhap tac gia: ");
        setTacGia(sc.nextLine());
        System.out.print("Nhap nam xuat ban: ");
        setNamXuatBan(sc.nextInt());
        System.out.print("Nhap ngay nhap: ");
        ngay = sc.nextInt();
        System.out.print("Nhap thang nhap: ");
        thang = sc.nextInt();
        System.out.print("Nhap nam nhap: ");
        nam = sc.nextInt();
        System.out.print("Nhap don gia: ");
        setDonGia(sc.nextDouble());
        System.out.print("Nhap so luong: ");
        setSoLuong(sc.nextInt());
        sc.nextLine();
        System.out.print("Nhap nha xuat ban: ");
        nhaXuatBan = sc.nextLine();
    }

    public void xuat() 
    {
        System.out.println("Ma sach: " + maSach);
        System.out.println("Tieu de: " + tieuDe);
        System.out.println("Tac gia: " + tacGia);
        System.out.println("Nam xuat ban: " + namXuatBan);
        System.out.println("Ngay nhap: " + ngay + "/" + thang + "/" + nam);
        System.out.println("Don gia: " + donGia);
        System.out.println("So luong: " + soLuong);
        System.out.println("Nha xuat ban: " + nhaXuatBan);
    }
}
class SachGiaoKhoa extends Sach 
{
    private int tinhTrang;   
    public int loaiSach() 
    {
        return 1;
    }
    public void nhap() 
    {
        super.nhap();
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap tinh trang (1: Moi | 2: Cu): ");
        tinhTrang = sc.nextInt();
        tinhThanhtien();
    }
    public double tinhThanhtien() 
    {
        if (tinhTrang == 1) 
            thanhTien = soLuong * donGia;
        else 
            thanhTien = soLuong * donGia * 0.5;
        return thanhTien;
    }

    public void xuat() 
    {
        System.out.println("Loai sach: Sach giao khoa");
        super.xuat();
        if (tinhTrang == 1) 
            System.out.println("Tinh trang: Moi");
        else 
            System.out.println("Tinh trang: Cu");
        System.out.println("Thanh tien: " + thanhTien);
    }
}


class SachThamKhao extends Sach 
{
    private double thue;
    public int loaiSach() 
    {
        return 2;
    }
    public void nhap() 
    {
        super.nhap();
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap thue: ");
        thue = sc.nextDouble();
        tinhThanhtien();
    }
    public double tinhThanhtien() 
    {
        thanhTien = soLuong * donGia + thue;
        return thanhTien;
    }
    public void xuat() 
    {
        System.out.println("Loai sach: Sach tham khao");
        super.xuat();
        System.out.println("Thue: " + thue);
        System.out.println("Thanh tien: " + thanhTien);
    }
}

class DSSach 
{
    private ArrayList<Sach> ds = new ArrayList<>();
    private double tongtien=0;  
    public void them(Sach s) 
    {
        s.tinhThanhtien();
        ds.add(s);
        tongtien += s.getThanhTien();
        
        System.out.println("=>>Da them sach thanh cong!");
        System.out.println("Tong thanh tien hien tai: " + tongtien);
    }

    public double tongtiensachgk() 
    {
        double tongTienGK = 0;
        for (Sach s : ds) 
            if (s.loaiSach() == 1) 
                tongTienGK += s.getThanhTien();
        return tongTienGK;
    }
    public double tongtiensachtk() 
    {
        double tongTienTK = 0;
        for (Sach s : ds) 
            if (s.loaiSach() == 2) 
                tongTienTK += s.getThanhTien();
        return tongTienTK;
    }
    public double tongTienTatCaSach() 
    {
    return tongtiensachgk() + tongtiensachtk();
    }

    public void xuatDS() 
    {
        if (ds.isEmpty()) 
            System.out.println("Danh sach chua co cuon sach nao!");
        else
        {     
            for (int i = 0; i < ds.size(); i++) 
            {
                System.out.println("\nCuon sach thu " + (i + 1));
                ds.get(i).xuat();
            }
            System.out.println("\nTong thanh tien cua sach giao khoa: " + tongtiensachgk());
            System.out.println("Tong thanh tien cua sach tham khao: " + tongtiensachtk());
            System.out.println("Tong thanh tien cua tat ca sach: " + tongTienTatCaSach());
        }    
    }
    public void xoa(String ma) 
    {
        boolean daXoa = false;
        for (int i = 0; i < ds.size(); i++) 
            if (ds.get(i).getMaSach().equalsIgnoreCase(ma)) 
            {
                double tienxoa= ds.get(i).getThanhTien();
                ds.remove(i);
                tongtien -= tienxoa;
                daXoa = true;
                System.out.println("Da xoa sach co ma: " + ma);
                break;
            }
        if (daXoa == false) 
            System.out.println("Khong tim thay ma sach " + ma + " de xoa");
    }

    public void capNhat(String ma) 
    {
        boolean daSua = false;
        for (int i = 0; i < ds.size(); i++) 
            if (ds.get(i).getMaSach().equalsIgnoreCase(ma)) 
            {
                double tienSua = ds.get(i).getThanhTien();
                tongtien = tongtien - tienSua;
                System.out.println("Da tim thay sach! Nhap lai thong tin moi:");
                ds.get(i).nhap();
                tongtien = tongtien + ds.get(i).getThanhTien();
                daSua = true;
                System.out.println("=>>Da cap nhat thanh cong!");
                break;
            }
        if (daSua == false) 
            System.out.println("Khong tim thay ma sach " + ma + " de cap nhat!");
    }

    public void thongKe() 
    {
        int demGK = 0;
        int demTK = 0;
        for(Sach s : ds) 
        {
           if(s instanceof SachGiaoKhoa)
           {
            SachGiaoKhoa sgk= (SachGiaoKhoa) s;
            demGK++;
           }
           else if(s instanceof SachThamKhao)
           {
            SachThamKhao stk= (SachThamKhao) s;
            demTK++;
           }
        }   
        double tongTienGK = tongtiensachgk();
        double tongTienTK = tongtiensachtk();
        double tongTienTatCa = tongTienTatCaSach();
        System.out.println("So luong sach giao khoa: " + demGK + " | Tong thanh tien sach giao khoa: " + tongTienGK);   
        System.out.println("So luong sach tham khao: " + demTK + " | Tong thanh tien sach tham khao: " + tongTienTK);   
        System.out.println("Tong so luong sach: " + (demGK + demTK) + " | Tong thanh tien tat ca sach: " + tongTienTatCa);   
    }
}
public class BTT10 
{
     public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        DSSach dsSach = new DSSach();
        int chon;
        do 
        {
            System.out.println("\nMENU QUAN LY THU VIEN");
            System.out.println("1. Them sach giao khoa");
            System.out.println("2. Them sach tham khao");
            System.out.println("3. Hien thi danh sach sach");
            System.out.println("4. Xoa sach theo ma");
            System.out.println("5. Cap nhat sach theo ma");
            System.out.println("6. Thong ke theo loai sach");
            System.out.println("7. Thoat");
            System.out.print("Moi ban chon chuc nang (1-7): ");
            chon = sc.nextInt();
            sc.nextLine();
            switch (chon) 
            {
                case 1: 
                {
                    SachGiaoKhoa sgk = new SachGiaoKhoa();
                    sgk.nhap();
                    dsSach.them(sgk);
                    break;
                }
                case 2: 
                {
                    SachThamKhao stk = new SachThamKhao();
                    stk.nhap();
                    dsSach.them(stk);
                    break;
                }
                case 3: 
                {
                    dsSach.xuatDS();
                    break;
                }
                case 4: 
                {
                    System.out.print("Nhap ma sach can xoa: ");
                    dsSach.xoa(sc.nextLine());
                    break;
                }
                case 5: 
                {
                    System.out.print("Nhap ma sach can cap nhat: ");
                    dsSach.capNhat(sc.nextLine());
                    break;
                }
                case 6: 
                {
                    dsSach.thongKe();
                    break;
                }
                case 7: 
                {
                    System.out.println("Da thoat chuong trinh.");
                    break;
                }
                default: 
                {
                    System.out.println("Lua chon khong hop le! Vui long chon tu 1 den 7.");
                    break;
                }
            }
        } while (chon != 7);
    }
}
