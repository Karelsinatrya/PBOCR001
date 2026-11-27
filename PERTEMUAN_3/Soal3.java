import java.util.Scanner;

public class Soal3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan jumlah pembelian (Rp): ");
        double total = input.nextDouble();

        double persenDiskon;
        if (total >= 500000) {
            persenDiskon = 20;
        } else if (total >= 200000) {
            persenDiskon = 10;
        } else if (total >= 100000) {
            persenDiskon = 5;
        } else {
            persenDiskon = 0;
        }

        double diskon = total * persenDiskon / 100;
        double bayar = total - diskon;

        System.out.println("Jumlah pembelian : Rp " + total);
        System.out.println("Diskon           : " + persenDiskon + "% (Rp " + diskon + ")");
        System.out.println("Total bayar      : Rp " + bayar);
        input.close();
    }
}