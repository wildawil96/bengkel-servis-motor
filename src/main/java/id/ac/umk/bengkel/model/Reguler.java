
package id.ac.umk.bengkel.model;

public class Reguler extends Pelanggan {

    // Constructor
    public Reguler(int idPelanggan, String namaPelanggan,
                   String noHp, String alamat) {

        super(idPelanggan, namaPelanggan, noHp, alamat);
    }

    // Override method hitungDiskon
    @Override
    public double hitungDiskon(double total) {
        return 0;
    }

    // Override method jenis pelanggan
    @Override
    public String getJenisPelanggan() {
        return "REGULER";
    }
}
