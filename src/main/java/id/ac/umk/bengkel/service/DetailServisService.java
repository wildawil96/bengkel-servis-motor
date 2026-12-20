
package id.ac.umk.bengkel.service;

import id.ac.umk.bengkel.dao.DetailServisDAO;

public class DetailServisService {

    private final DetailServisDAO detailDAO;

    public DetailServisService() {
        detailDAO = new DetailServisDAO();
    }

    // Menambahkan rincian transaksi
    public boolean tambahDetail(
            int idServis,
            int idItem,
            int jumlah,
            double hargaSatuan) {

        if (idServis <= 0 || idItem <= 0) {
            return false;
        }

        if (jumlah <= 0 || hargaSatuan <= 0) {
            return false;
        }

        return detailDAO.tambah(
                idServis,
                idItem,
                jumlah,
                hargaSatuan
        );
    }

    // Menghapus rincian berdasarkan transaksi
    public boolean hapusDetail(int idServis) {

        if (idServis <= 0) {
            return false;
        }

        return detailDAO.hapusBerdasarkanServis(idServis);
    }

    // Menghitung total biaya transaksi
    public double hitungTotal(int idServis) {

        if (idServis <= 0) {
            return 0;
        }

        return detailDAO.hitungTotal(idServis);
    }
}
