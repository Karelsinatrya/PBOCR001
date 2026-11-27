import java.util.Scanner;

public class Livecoding{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double phi = 3.14;
        double jariJari;

        System.out.print("Masukan jari-jari lingkaran: ");
        jariJari = input.nextDouble();

        double keliling = 2 * phi * jariJari;
        System.err.println("Keliling lingkaran = " + keliling);

        input.close();
    }
}