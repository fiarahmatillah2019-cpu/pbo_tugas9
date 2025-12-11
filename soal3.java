package T9_PraktikumPBO;

public class soal3 {
    public static void main(String[] args) {
        Kubus k = new Kubus(5); // sisi = 5
        System.out.println("Sisi kubus = " + k.getSisi());
        System.out.println("Volume kubus = " + k.hitungVolume());
        // ubah sisi via setter
        k.setSisi(3);
        System.out.println("Sisi diubah -> " + k.getSisi());
        System.out.println("Volume kubus = " + k.hitungVolume());
    }
}

class Kubus {
    private double sisi; // private

    public Kubus(double sisi) {
        this.sisi = sisi;
    }

    // public getter/setter
    public double getSisi() {
        return sisi;
    }

    public void setSisi(double sisi) {
        this.sisi = sisi;
    }

    public double hitungVolume() {
        return sisi * sisi * sisi;
    }
}
