package T9_PraktikumPBO;

public class soal2 {
    public static void main(String[] args) {
        // contoh: alas = 10, tinggi = 6
        Segitiga s = new Segitiga(10, 6);
        System.out.println("Luas segitiga = " + s.hitungLuas());
    }
}

class Segitiga {
    protected double alas;
    protected double tinggi;

    public Segitiga(double alas, double tinggi) {
        this.alas = alas;
        this.tinggi = tinggi;
    }

    public double hitungLuas() {
        return (this.alas * this.tinggi) / 2.0;
    }
}

