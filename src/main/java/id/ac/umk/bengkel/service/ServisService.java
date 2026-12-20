
package id.ac.umk.bengkel.service;

import id.ac.umk.bengkel.dao.ServisDAO;

public class ServisService {

    private final ServisDAO servisDAO;

    public ServisService() {
        servisDAO = new ServisDAO();
    }

    // Membuat transaksi servis baru
    public boolean tambahServis(
            String kodeServis,
            int idPelanggan,
            int idPetugas,
            String noPolisi,
            String merkMotor,
            String tipeMotor,
            String keluhan) {

        if (kodeServis == null || kodeServis.trim().isEmpty()) {
            return false;
        }

        if (idPelanggan <= 0 || idPetugas <= 0) {
            return false;
        }

        if (noPolisi == null || noPolisi.trim().isEmpty()) {
            return false;
        }

        if (merkMotor == null || merkMotor.trim().isEmpty()) {
            return false;
        }

        if (tipeMotor == null || tipeMotor.trim().isEmpty()) {
            return false;
        }

        if (keluhan == null || keluhan.trim().isEmpty()) {
            return false;
        }

        return servisDAO.tambah(
                kodeServis.trim(),
                idPelanggan,
                idPetugas,
                noPolisi.trim(),
                merkMotor.trim(),
                tipeMotor.trim(),
                keluhan.trim()
        );
    }

    // Mengubah status transaksi
    public boolean ubahStatus(int idServis, String status) {

        if (idServis <= 0 || status == null) {
            return false;
        }

        String[] statusValid = {
            "MENUNGGU",
            "DIKERJAKAN",
            "SELESAI",
            "DIAMBIL"
        };

        boolean valid = false;

        for (String s : statusValid) {
            if (s.equalsIgnoreCase(status)) {
                valid = true;
                break;
            }
        }

        if (!valid) {
            return false;
        }

        return servisDAO.ubahStatus(
                idServis,
                status.toUpperCase()
        );
    }

    // Menghapus transaksi
    public boolean hapusServis(int idServis) {

        if (idServis <= 0) {
            return false;
        }

        return servisDAO.hapus(idServis);
    }
}
