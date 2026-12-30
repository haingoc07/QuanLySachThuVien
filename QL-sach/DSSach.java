import java.util.ArrayList;
import java.io.FileWriter;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.BufferedReader;


public class DSSach {
    private ArrayList<Sach> ds = new ArrayList<Sach>();
    private int timViTri(String maSach) throws Exception
    {
        for(int i=0;i<ds.size();i++)
            if(ds.get(i).getmaSach().equals(maSach))
                return i;
        throw new Exception("Khong tim thay sach co ma "+maSach);
    }

    public void them(Sach s)
    {
        s.tinhThanhTien();
        ds.add(s);
    }

    public void nhapSach()
    {
        System.out.print("Chon loai 1:Sach giao khoa, 2:Sach tham khao: ");
        int loai=Integer.parseInt(Sach.sc.nextLine());
        Sach s;
        if(loai==1)
            s=new SachGiaoKhoa();
        else
            s=new SachThamKhao();
        s.nhap();
        them(s);
    }

    public void xuatDS()
    {
        for(int i=0;i<ds.size();i++)
            System.out.println(ds.get(i));
    }

    public void timKiem(String maSach) throws Exception
    {
        System.out.println(ds.get(timViTri(maSach)));
    }

    public void sua(String maSach) throws Exception
    {
        ds.get(timViTri(maSach)).nhap();
    }
    public void xoa(String maSach) throws Exception
    {
        ds.remove(timViTri(maSach));
    }

    
    public void thongKe()
    {
        double tongGK=0;
        double tongTK=0;
        for(int i=0;i<ds.size();i++)
        {
            if(ds.get(i).getloaiSach()==1)
                tongGK=tongGK+ds.get(i).tinhThanhTien();
            else
                tongTK=tongTK+ds.get(i).tinhThanhTien();
        }
        System.out.println("Tong tien sach giao khoa: "+tongGK);
        System.out.println("Tong tien sach tham khao: "+tongTK);
        System.out.println("Tong tien tat ca sach: "+(tongGK+tongTK));
    }

   public void trungBinhDonGiaSTK()
    {
        double tong=0;
        int dem=0;
        for(int i=0;i<ds.size();i++)
            if(ds.get(i).getloaiSach()==2)
            {
                tong=tong+ds.get(i).getdonGia();
                dem++;
            }
        if(dem==0)
            System.out.println("Khong co sach tham khao");
        else
            System.out.println("Trung binh don gia sach tham khao: "+tong/dem);
    }

    
    public void xuatSGKtheoNXB(String nxb)
    {
        for(int i=0;i<ds.size();i++)
            if(ds.get(i).getloaiSach()==1 && ds.get(i).getnhaXuatBan().equals(nxb))
                System.out.println(ds.get(i));
    }

   
    public void ghiFile() throws Exception
    {
        BufferedWriter bw=new BufferedWriter(new FileWriter("SACH.TXT"));
        for(int i=0;i<ds.size();i++)
        {
            Sach s=ds.get(i);
            String them;
            if(s.getloaiSach()==1)
                them=""+((SachGiaoKhoa)s).gettinhTrang();
            else
                them=""+((SachThamKhao)s).getthue();
            bw.write(s.getloaiSach()+"\n"+s.getmaSach()+"\n"+s.gettenSach()+"\n"+s.gettacGia()+"\n"+s.getnhaXuatBan()+"\n"+s.getnamXuatBan()+"\n"+s.getsoLuong()+"\n"+s.getdonGia()+"\n"+them+"\n");
        }
        bw.close();
    }

    
    public void docFile() throws Exception
    {
        BufferedReader br=new BufferedReader(new FileReader("SACH.TXT"));
        ds.clear();
        String loai=br.readLine();
        while(loai!=null)
        {
            String ma=br.readLine();
            String ten=br.readLine();
            String tacGia=br.readLine();
            String nxb=br.readLine();
            String nam=br.readLine();
            String sl=br.readLine();
            String gia=br.readLine();
            String them=br.readLine();
            try
            {
                if(loai.equals("1"))
                    them(new SachGiaoKhoa(ma,ten,tacGia,nxb,Integer.parseInt(nam),Integer.parseInt(sl),Double.parseDouble(gia),Integer.parseInt(them)));
                else
                    them(new SachThamKhao(ma,ten,tacGia,nxb,Integer.parseInt(nam),Integer.parseInt(sl),Double.parseDouble(gia),Double.parseDouble(them)));
            }
            catch(Exception e)
            {
                System.out.println("Bo qua sach "+ma+" vi du lieu loi: "+e.getMessage());
            }
            loai=br.readLine();
        }
        br.close();
    }
}