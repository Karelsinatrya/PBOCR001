import java.util.Scanner;

public class Soal2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan sebuah bilangan bulat: ");
        int n = input.nextInt();

        if (n % 2 == 0) {
            System.out.println(n + " adalah bilangan GENAP");
        } else {
            System.out.println(n + " adalah bilangan GANJIL");
        }
        input.close();
    }
}