public class Main {
    public static void main(String[] args) {
        MayChieu lcd = new MayChieuLCD("Epson", 3700, 3);
        MayChieu dlp = new MayChieuDLP("BenQ", 4000, 6);

        lcd.batMay();
        lcd.hienThiThongTin();

        System.out.println("----------------------------------------");

        dlp.batMay();
        dlp.hienThiThongTin();
        dlp.tatMay();
    }
}