public class Main {
    public static void main(String[] args) {
        DSSach ds=new DSSach();
        int chon=-1;

        do{
            System.out.println("\n1. Nhap danh sach");
            System.out.println("2. Xuat danh sach");
            System.out.println("3. Tim kiem sach");
            System.out.println("4. Sua sach");
            System.out.println("5. Xoa sach");
            System.out.println("6. Thong ke tong tien");
            System.out.println("7. Trung binh don gia sach tham khao");
            System.out.println("8. Xuat sach giao khoa theo nha xuat ban");
            System.out.println("9. Ghi file");
            System.out.println("10. Doc file");
            System.out.println("0. Thoat");
            System.out.print("Chon: ");
            try
            {
                chon=Integer.parseInt(Sach.sc.nextLine());

                if(chon==1)
                    ds.nhapSach();
                else if(chon==2)
                    ds.xuatDS();
                else if(chon==3)
                {
                    System.out.print("Nhap ma sach can tim: ");
                    ds.timKiem(Sach.sc.nextLine());
                }
                else if(chon==4)
                {
                    System.out.print("Nhap ma sach can sua: ");
                    ds.sua(Sach.sc.nextLine());
                }
                else if(chon==5)
                {
                    System.out.print("Nhap ma sach can xoa: ");
                    ds.xoa(Sach.sc.nextLine());
                }
                else if(chon==6)
                    ds.thongKe();
                else if(chon==7)
                    ds.trungBinhDonGiaSTK();
                else if(chon==8)
                {
                    System.out.print("Nhap nha xuat ban: ");
                    ds.xuatSGKtheoNXB(Sach.sc.nextLine());
                }
                else if(chon==9)
                    ds.ghiFile();
                else if(chon==10)
                    ds.docFile();
            }
            catch(NumberFormatException e)
            {
                System.out.println("Loi: ban phai nhap so");
            }
            catch(Exception e)
            {
                System.out.println("Loi: "+e.getMessage());
            }
        }while(chon!=0);
    }
}