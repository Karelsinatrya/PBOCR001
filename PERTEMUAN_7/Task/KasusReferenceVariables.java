public class KasusReferenceVariables {
    static void ubahDataArray(int[] dataRef) {
        dataRef[0] = 500;
        System.out.println("Nilai di dalam fungsi ubah Data Array   : " + dataRef[0]);
    }

    public static void main(String[] args) {
        int[] dataAsli = {50};
        System.out.println("Nilai sebelum fungsi dipanggil          : " + dataAsli[0]);
        ubahDataArray(dataAsli);
        System.out.println("Nilai setelah fungsi selesai            : " + dataAsli[0]);
    }
}
