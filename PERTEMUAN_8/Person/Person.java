package Person;

import java.util.Scanner;

interface Pelajar {
    void belajar();
}

public class Person {
    String Nama;
    int Umur;

    void Perkenalan(){
        System.out.println("Halo, Nama saya " + Nama);
    }
}

class mahasiswa extends Person implements Pelajar {
    String matakuliah;

    public void belajar(){
        System.out.println("Saya Sedang Belajar " + matakuliah);
    }
}

class main3 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        mahasiswa s = new mahasiswa();

        System.out.print("Nama       : ");
        s.Nama = sc.nextLine();
        System.out.print("Matakuliah : ");
        s.matakuliah = sc.nextLine();
        System.out.print("Umur       : ");
        s.Umur = sc.nextInt();

        System.out.println("\n--- HASIL ---");
        s.Perkenalan();
        s.belajar();
        System.out.println("Umur : " + s.Umur);
    }
}
