import java.util.Stack;
import java.util.Collections;
import java.util.Comparator;

public class ManajemenProduk {

    Stack<Produk> stackProduk = new Stack<>();

    public void tambahProduk(Produk p) {
        stackProduk.push(p);
    }

    public Produk hapusProduk() throws Exception {

        if(stackProduk.isEmpty()) {
            throw new Exception("Stok kosong!");
        }

        return stackProduk.pop();
    }

    public Stack<Produk> getProduk() {
        return stackProduk;
    }

    public void sortHarga() {

        Collections.sort(stackProduk, new Comparator<Produk>() {

            @Override
            public int compare(Produk o1, Produk o2) {
                return o1.harga - o2.harga;
            }
        });
    }

    public Produk cariProduk(String nama) {

        for(Produk p : stackProduk) {

            if(p.nama.equalsIgnoreCase(nama)) {
                return p;
            }
        }

        return null;
    }
}