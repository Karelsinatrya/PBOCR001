import java.util.Scanner;

public class KelilingLingkaran {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jari-jari lingkaran: ");
        double jariJari = input.nextDouble();

        double phi = 3.14;
        double keliling = 2 * phi * jariJari;

        System.out.println("Keliling Lingkaran = " + keliling);
    }
}
