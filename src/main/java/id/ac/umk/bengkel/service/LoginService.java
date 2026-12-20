
package id.ac.umk.bengkel.service;

import id.ac.umk.bengkel.dao.PetugasDAO;

public class LoginService {

    private final PetugasDAO petugasDAO;

    public LoginService() {
        petugasDAO = new PetugasDAO();
    }

    // Memeriksa username dan password
    public boolean login(String username, String password) {

        if (username == null || username.trim().isEmpty()) {
            return false;
        }

        if (password == null || password.trim().isEmpty()) {
            return false;
        }

        return petugasDAO.login(username.trim(), password);
    }

    // Mengambil nama petugas
    public String getNamaPetugas(String username) {
        return petugasDAO.ambilNamaPetugas(username);
    }

    // Mengambil ID petugas
    public int getIdPetugas(String username) {
        return petugasDAO.ambilIdPetugas(username);
    }
}
