import  java.util.Scanner;

public class PersegiPanjang{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double panjang, lebar;

        System.out.print("Masukan panjang: ");
        panjang = input.nextDouble();
        System.out.println("Masukan Lebar: ");
        lebar = input.nextDouble();

        double luas = panjang * lebar;
        System.out.println("Luas persegi panjang = " + luas);

        input.close();
    }
}