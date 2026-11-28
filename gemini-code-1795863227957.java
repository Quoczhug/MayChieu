public class MayChieuDLP extends MayChieu {
    private int soVungBanhXeMau;

    public MayChieuDLP(String hangSanXuat, int doSangLumens, int soVungBanhXeMau) {
        super(hangSanXuat, doSangLumens);
        this.soVungBanhXeMau = soVungBanhXeMau;
    }

    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("Cong nghe: DLP | So vung banh xe mau: " + soVungBanhXeMau);
    }

    public int getSoVungBanhXeMau() {
        return soVungBanhXeMau;
    }
}