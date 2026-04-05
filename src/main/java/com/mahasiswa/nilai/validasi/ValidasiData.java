package com.mahasiswa.nilai.validasi;

/**
 * Modul Validasi Data
 * 
 * Modul ini bertanggung jawab untuk memvalidasi input nilai mahasiswa.
 * Modul ini terisolasi dari modul lain dan hanya melakukan validasi.
 * 
 * Aturan validasi:
 * 1. Semua nilai harus antara 0-100 → valid
 * 2. Jika ada nilai < 0 atau > 100 → tidak valid
 * 3. Jika semua nilai = 0 → tidak valid (dianggap belum input)
 */
public class ValidasiData {

    /**
     * Memvalidasi apakah satu nilai berada dalam rentang 0-100.
     *
     * @param nilai nilai yang akan divalidasi
     * @return true jika nilai berada dalam rentang 0-100, false jika tidak
     */
    public boolean isNilaiDalamRentang(double nilai) {
        return nilai >= 0 && nilai <= 100;
    }

    /**
     * Mengecek apakah semua nilai bernilai 0 (dianggap belum input).
     *
     * @param nilaiTugas nilai tugas
     * @param nilaiUts   nilai UTS
     * @param nilaiUas   nilai UAS
     * @return true jika semua nilai = 0, false jika tidak
     */
    public boolean isSemuaNilaiNol(double nilaiTugas, double nilaiUts, double nilaiUas) {
        return nilaiTugas == 0 && nilaiUts == 0 && nilaiUas == 0;
    }

    /**
     * Memvalidasi keseluruhan data nilai mahasiswa.
     * 
     * Aturan:
     * - Semua nilai harus dalam rentang 0-100
     * - Tidak boleh semua nilai = 0
     *
     * @param nilaiTugas nilai tugas
     * @param nilaiUts   nilai UTS
     * @param nilaiUas   nilai UAS
     * @return true jika data valid, false jika tidak valid
     */
    public boolean validasi(double nilaiTugas, double nilaiUts, double nilaiUas) {
        // Cek apakah semua nilai dalam rentang 0-100
        if (!isNilaiDalamRentang(nilaiTugas)) {
            return false;
        }
        if (!isNilaiDalamRentang(nilaiUts)) {
            return false;
        }
        if (!isNilaiDalamRentang(nilaiUas)) {
            return false;
        }

        // Cek apakah semua nilai = 0 (belum input)
        if (isSemuaNilaiNol(nilaiTugas, nilaiUts, nilaiUas)) {
            return false;
        }

        return true;
    }
}
