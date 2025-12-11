package T9_PraktikumPBO;

class Hewan {
    protected String nama;

    public Hewan(String nama) {
        this.nama = nama;
    }

    public void makan() {
        System.out.println(nama + " sedang makan.");
    }
}

class Kucing extends Hewan {

    public Kucing(String nama) {
        super(nama);
    }

    public String display() {
        return this.nama;
    }
}

public class soal4 {
    public static void main(String[] args) {
        Kucing k = new Kucing("Jiji");
        k.makan();
        System.out.println("Display: " + k.display());
    }
}


