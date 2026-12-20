
package id.ac.umk.bengkel.model;

public class Jasa extends ItemServis {

    // Constructor
    public Jasa(int idItem, String namaItem,
                double harga, int stok,
                String satuan, String keterangan) {

        super(idItem, namaItem, harga, stok, satuan, keterangan);
    }

    // Override jenis item
    @Override
    public String getJenisItem() {
        return "JASA";
    }

    // Override perhitungan subtotal
    @Override
    public double hitungSubtotal(int jumlah) {
        return getHarga() * jumlah;
    }
}
