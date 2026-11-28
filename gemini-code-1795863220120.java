public class MayChieu {
    private String hangSanXuat;
    private int doSangLumens;
    private boolean dangBat;

    public MayChieu(String hangSanXuat, int doSangLumens) {
        this.hangSanXuat = hangSanXuat;
        this.doSangLumens = doSangLumens;
        this.dangBat = false;
    }

    public void batMay() {
        dangBat = true;
        System.out.println("Da bat may chieu " + hangSanXuat + ".");
    }

    public void tatMay() {
        dangBat = false;
        System.out.println("Da tat may chieu " + hangSanXuat + ".");
    }

    public void hienThiThongTin() {
        System.out.println("Hang san xuat: " + hangSanXuat
                + " | Do sang: " + doSangLumens + " lumens"
                + " | Trang thai: " + (dangBat ? "Dang bat" : "Dang tat"));
    }

    public String getHangSanXuat() {
        return hangSanXuat;
    }

    public int getDoSangLumens() {
        return doSangLumens;
    }

    public boolean isDangBat() {
        return dangBat;
    }
}