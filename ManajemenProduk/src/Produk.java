public class Produk {
    String nama;
    String kategori;
    int harga;

    public Produk(String nama, String kategori, int harga) {
        this.nama = nama;
        this.kategori = kategori;
        this.harga = harga;
    }

    @Override
    public String toString() {
        return nama + " | " + kategori + " | " + harga;
    }
}