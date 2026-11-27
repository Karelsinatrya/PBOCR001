package Fruits;

import java.util.Scanner;

public class Fruits {
    String color;

    void info() {
        System.out.println("Ini adalah sebuah Buah");
    }
}

class CitrusFruits extends Fruits {
    String taste;

    void Citrusinfo() {
        System.out.println("ini adalah buah citrus");
    }
}

class Orange extends CitrusFruits {
    String name;

    void Orangeinfo() {
        System.out.println("Namaku adalah " + name);
    }
}

class main2 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        Orange o = new Orange();

        System.out.print("Nama buah  : ");
        o.name = sc.nextLine();
        System.out.print("Warna buah : ");
        o.color = sc.nextLine();
        System.out.print("Rasa buah  : ");
        o.taste = sc.nextLine();

        System.out.print("==== HASIL ==== \n");
        o.info();
        o.Citrusinfo();
        o.Orangeinfo();
        System.out.println("Warna      : " + o.color);
        System.out.println("Rasa       : " + o.taste);
    }
}
