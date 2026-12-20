
package id.ac.umk.bengkel.service;

import id.ac.umk.bengkel.dao.ItemServisDAO;
import id.ac.umk.bengkel.model.ItemServis;

import java.util.List;

public class ItemServisService {

    private final ItemServisDAO itemDAO;

    public ItemServisService() {
        itemDAO = new ItemServisDAO();
    }

    // Menambahkan jasa atau sparepart
    public boolean tambahItem(ItemServis item) {

        if (item == null) {
            return false;
        }

        if (item.getNamaItem() == null
                || item.getNamaItem().trim().isEmpty()) {
            return false;
        }

        if (item.getHarga() <= 0 || item.getStok() < 0) {
            return false;
        }

        return itemDAO.tambah(item);
    }

    // Menampilkan semua item
    public List<ItemServis> tampilSemua() {
        return itemDAO.tampilSemua();
    }

    // Mengubah data item
    public boolean ubahItem(ItemServis item) {

        if (item == null || item.getIdItem() <= 0) {
            return false;
        }

        if (item.getHarga() <= 0 || item.getStok() < 0) {
            return false;
        }

        return itemDAO.ubah(item);
    }

    // Menghapus item
    public boolean hapusItem(int idItem) {

        if (idItem <= 0) {
            return false;
        }

        return itemDAO.hapus(idItem);
    }

    // Mencari item berdasarkan nama
    public List<ItemServis> cariItem(String keyword) {

        if (keyword == null) {
            keyword = "";
        }

        return itemDAO.cari(keyword.trim());
    }
}
