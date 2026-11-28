public class MayChieuLCD extends MayChieu {
    private int soTamLCD;

    public MayChieuLCD(String hangSanXuat, int doSangLumens, int soTamLCD) {
        super(hangSanXuat, doSangLumens);
        this.soTamLCD = soTamLCD;
    }

    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("Cong nghe: LCD | So tam LCD: " + soTamLCD);
    }

    public int getSoTamLCD() {
        return soTamLCD;
    }
}