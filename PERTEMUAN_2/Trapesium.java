import java.util.Scanner;

    public class Trapesium {
        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);

            double SisiA;
            double SisiB;
            double tinggi;

            System.out.print("Masukan SisiA: ");
            SisiA = input.nextDouble();
            System.out.print("Masukan SisiB: ");
            SisiB = input.nextDouble();
            System.err.print("Masukan tinggi: ");
            tinggi = input.nextDouble();
            
            Double luas = 0.5 * (SisiA + SisiB) * tinggi;
            System.err.print("Hasil Luas = " + luas);

            input.close();

        }
    }

