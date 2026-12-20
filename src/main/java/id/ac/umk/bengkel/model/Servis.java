
package id.ac.umk.bengkel.model;

import java.time.LocalDateTime;

public class Servis {

    private int idServis;
    private String kodeServis;
    private Pelanggan pelanggan;
    private int idPetugas;
    private String noPolisi;
    private String merkMotor;
    private String tipeMotor;
    private LocalDateTime tanggalServis;
    private String keluhan;
    private double totalBiaya;
    private String statusServis;

    public Servis(int idServis, String kodeServis,
                  Pelanggan pelanggan, int idPetugas,
                  String noPolisi, String merkMotor,
                  String tipeMotor, LocalDateTime tanggalServis,
                  String keluhan, double totalBiaya,
                  String statusServis) {

        this.idServis = idServis;
        this.kodeServis = kodeServis;
        this.pelanggan = pelanggan;
        this.idPetugas = idPetugas;
        this.noPolisi = noPolisi;
        this.merkMotor = merkMotor;
        this.tipeMotor = tipeMotor;
        this.tanggalServis = tanggalServis;
        this.keluhan = keluhan;
        this.totalBiaya = totalBiaya;
        this.statusServis = statusServis;
    }

    public int getIdServis() {
        return idServis;
    }

    public void setIdServis(int idServis) {
        this.idServis = idServis;
    }

    public String getKodeServis() {
        return kodeServis;
    }

    public void setKodeServis(String kodeServis) {
        this.kodeServis = kodeServis;
    }

    public Pelanggan getPelanggan() {
        return pelanggan;
    }

    public void setPelanggan(Pelanggan pelanggan) {
        this.pelanggan = pelanggan;
    }

    public int getIdPetugas() {
        return idPetugas;
    }

    public void setIdPetugas(int idPetugas) {
        this.idPetugas = idPetugas;
    }

    public String getNoPolisi() {
        return noPolisi;
    }

    public void setNoPolisi(String noPolisi) {
        this.noPolisi = noPolisi;
    }

    public String getMerkMotor() {
        return merkMotor;
    }

    public void setMerkMotor(String merkMotor) {
        this.merkMotor = merkMotor;
    }

    public String getTipeMotor() {
        return tipeMotor;
    }

    public void setTipeMotor(String tipeMotor) {
        this.tipeMotor = tipeMotor;
    }

    public LocalDateTime getTanggalServis() {
        return tanggalServis;
    }

    public void setTanggalServis(LocalDateTime tanggalServis) {
        this.tanggalServis = tanggalServis;
    }

    public String getKeluhan() {
        return keluhan;
    }

    public void setKeluhan(String keluhan) {
        this.keluhan = keluhan;
    }

    public double getTotalBiaya() {
        return totalBiaya;
    }

    public void setTotalBiaya(double totalBiaya) {
        this.totalBiaya = totalBiaya;
    }

    public String getStatusServis() {
        return statusServis;
    }

    public void setStatusServis(String statusServis) {
        this.statusServis = statusServis;
    }
}
