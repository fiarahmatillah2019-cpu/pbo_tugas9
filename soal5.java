package T9_PraktikumPBO;

class Produk {
    protected String judul;
    protected String penulis;

    public Produk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }
}

class Komik extends Produk {

    public Komik(String judul, String penulis) {
        super(judul, penulis);
    }

    public String getInfoProduk() {
        return "Komik   : " + judul + "   | Penulis   : " + penulis;
    }
}

class Games extends Produk {

    public Games(String judul, String penulis) {
        super(judul, penulis);
    }

    public String getInfoProduk() {
        return "Game    : " + judul + " | Developer : " + penulis;
    }
}

public class soal5 {
    public static void main(String[] args) {

        Komik komik = new Komik("Naruto", "Masashi Kishimoto");
        Games game = new Games("Valorant", "Riot Games");

        System.out.println(komik.getInfoProduk());
        System.out.println(game.getInfoProduk());
    }
}

