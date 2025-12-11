package T9_PraktikumPBO;

class Produk2 {
    protected String judul;
    protected String penulis;

    public Produk2(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }
}

class Komik2 extends Produk2 {
    private int jumlahHalaman;

    public Komik2(String judul, String penulis, int jumlahHalaman) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    public String getInfoProduk() {
        return "Komik   : " + judul + " | Penulis   : " + penulis + "   | Halaman     : " + jumlahHalaman;
    }
}

class Games2 extends Produk2 {
    private int waktuMain;

    public Games2(String judul, String penulis, int waktuMain) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    public String getInfoProduk() {
        return "Game    : " + judul + "     | Developer : " + penulis + " | Waktu Main  : " + waktuMain + " jam";
    }
}

public class soal6 {
    public static void main(String[] args) {

        Komik2 komik = new Komik2("One Piece", "Eiichiro Oda", 950);
        Games2 game = new Games2("GTA V", "Rockstar Games", 120);

        System.out.println(komik.getInfoProduk());
        System.out.println(game.getInfoProduk());
    }
}

