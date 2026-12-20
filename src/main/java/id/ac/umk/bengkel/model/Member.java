
package id.ac.umk.bengkel.model;

public class Member extends Pelanggan {

    // Diskon khusus member sebesar 10%
    private static final double DISKON_MEMBER = 0.10;

    // Constructor
    public Member(int idPelanggan, String namaPelanggan,
                  String noHp, String alamat) {

        super(idPelanggan, namaPelanggan, noHp, alamat);
    }

    // Override method hitungDiskon
    @Override
    public double hitungDiskon(double total) {
        return total * DISKON_MEMBER;
    }

    // Override method jenis pelanggan
    @Override
    public String getJenisPelanggan() {
        return "MEMBER";
    }
}
