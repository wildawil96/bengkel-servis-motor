
package id.ac.umk.bengkel.model;

public class DetailServis {

    private int idDetail;
    private int idServis;
    private ItemServis item;
    private int jumlah;
    private double hargaSatuan;
    private double subtotal;

    // Constructor
    public DetailServis(int idDetail, int idServis,
                        ItemServis item, int jumlah,
                        double hargaSatuan) {

        this.idDetail = idDetail;
        this.idServis = idServis;
        this.item = item;
        this.jumlah = jumlah;
        this.hargaSatuan = hargaSatuan;
        this.subtotal = hitungSubtotal();
    }

    // Menghitung subtotal
    public double hitungSubtotal() {
        return hargaSatuan * jumlah;
    }

    // Getter dan Setter
    public int getIdDetail() {
        return idDetail;
    }

    public void setIdDetail(int idDetail) {
        this.idDetail = idDetail;
    }

    public int getIdServis() {
        return idServis;
    }

    public void setIdServis(int idServis) {
        this.idServis = idServis;
    }

    public ItemServis getItem() {
        return item;
    }

    public void setItem(ItemServis item) {
        this.item = item;
    }

    public int getJumlah() {
        return jumlah;
    }

    public void setJumlah(int jumlah) {
        this.jumlah = jumlah;
        this.subtotal = hitungSubtotal();
    }

    public double getHargaSatuan() {
        return hargaSatuan;
    }

    public void setHargaSatuan(double hargaSatuan) {
        this.hargaSatuan = hargaSatuan;
        this.subtotal = hitungSubtotal();
    }

    public double getSubtotal() {
        return subtotal;
    }
}
