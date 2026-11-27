public class KasusSimpleVariables {
    static void ubahAngka(int angka) {
        angka = 99;
            System.out.println("Nilai di dalam fungsi ubahAngka: " + angka);
    }

    public static void main(String[] args) {
        int angkaAsli = 10;
            System.out.println("Nilai awal sebelum fungsi dipanggil: " + angkaAsli);
            ubahAngka(angkaAsli);
            System.out.println("Nilai setelah fungsi selesai: " + angkaAsli);
    }
}
