
package id.ac.umk.bengkel.service;

import id.ac.umk.bengkel.dao.PelangganDAO;
import id.ac.umk.bengkel.model.Pelanggan;
import java.util.List;

public class PelangganService {

    private final PelangganDAO pelangganDAO;

    public PelangganService() {
        pelangganDAO = new PelangganDAO();
    }

    // Menambahkan pelanggan
    public boolean tambahPelanggan(Pelanggan pelanggan) {

        if (pelanggan == null) {
            return false;
        }

        if (pelanggan.getNamaPelanggan() == null
                || pelanggan.getNamaPelanggan().trim().isEmpty()) {
            return false;
        }

        return pelangganDAO.tambah(pelanggan);
    }

    // Menampilkan semua pelanggan
    public List<Pelanggan> tampilSemua() {
        return pelangganDAO.tampilSemua();
    }

    // Mengubah pelanggan
    public boolean ubahPelanggan(Pelanggan pelanggan) {

        if (pelanggan == null || pelanggan.getIdPelanggan() <= 0) {
            return false;
        }

        return pelangganDAO.ubah(pelanggan);
    }

    // Menghapus pelanggan
    public boolean hapusPelanggan(int idPelanggan) {

        if (idPelanggan <= 0) {
            return false;
        }

        return pelangganDAO.hapus(idPelanggan);
    }

    // Mencari pelanggan
    public List<Pelanggan> cariPelanggan(String keyword) {

        if (keyword == null) {
            keyword = "";
        }

        return pelangganDAO.cari(keyword.trim());
    }
}
