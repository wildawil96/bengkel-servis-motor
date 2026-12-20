
package id.ac.umk.bengkel.model;

public abstract class ItemServis {

    // Atribut
    private int idItem;
    private String namaItem;
    private double harga;
    private int stok;
    private String satuan;
    private String keterangan;

    // Constructor
    public ItemServis(int idItem, String namaItem,
                      double harga, int stok,
                      String satuan, String keterangan) {

        this.idItem = idItem;
        this.namaItem = namaItem;
        this.harga = harga;
        this.stok = stok;
        this.satuan = satuan;
        this.keterangan = keterangan;
    }

    // Getter dan Setter
    public int getIdItem() {
        return idItem;
    }

    public void setIdItem(int idItem) {
        this.idItem = idItem;
    }

    public String getNamaItem() {
        return namaItem;
    }

    public void setNamaItem(String namaItem) {
        this.namaItem = namaItem;
    }

    public double getHarga() {
        return harga;
    }

    public void setHarga(double harga) {
        this.harga = harga;
    }

    public int getStok() {
        return stok;
    }

    public void setStok(int stok) {
        this.stok = stok;
    }

    public String getSatuan() {
        return satuan;
    }

    public void setSatuan(String satuan) {
        this.satuan = satuan;
    }

    public String getKeterangan() {
        return keterangan;
    }

    public void setKeterangan(String keterangan) {
        this.keterangan = keterangan;
    }

    // Method abstract
    public abstract String getJenisItem();

    public abstract double hitungSubtotal(int jumlah);
}
