package T9_PraktikumPBO;

public class soal1 {
    public static void main(String[] args) {
        System.out.println("Macam-macam hewan:");
        System.out.println("- hewan berkaki dua");
        System.out.println("- hewan berkaki enam");
        System.out.println("- hewan berkaki empat");
        System.out.println("- hewan berkaki delapan");
        System.out.println("\nContoh hewan:");
        System.out.println("- hewan berkaki dua: kangguru, ayam, bebek, dll");
        System.out.println("- hewan berkaki enam: capung, nyamuk, kupu-kupu, dll");
        System.out.println("- hewan berkaki empat: kucing, anjing, kuda, dll");
        System.out.println("- hewan berkaki delapan: kepiting, belalang, laba-laba, dll");

        // contoh penggunaan kelas
        Hewan h1 = new Hewan("Kangguru", 2);
        Hewan h2 = new Hewan("Kucing", 4);
        Hewan h3 = new Hewan("Laba-laba", 8);

        System.out.println("\nContoh objek Hewan:");
        System.out.println(h1);
        System.out.println(h2);
        System.out.println(h3);
    }
}

class Hewan {
    protected String nama;
    protected int jumlahKaki;

    public Hewan(String nama, int jumlahKaki) {
        this.nama = nama;
        this.jumlahKaki = jumlahKaki;
    }

    @Override
    public String toString() {
        return "Hewan{nama='" + nama + "', kaki=" + jumlahKaki + "}";
    }
}

