package com.mahasiswa.nilai.komputasi;

/**
 * Modul Penentuan Kelulusan
 * 
 * Modul ini bertanggung jawab untuk menentukan status kelulusan mahasiswa
 * berdasarkan nilai akhir yang telah dihitung.
 * 
 * Aturan penentuan kelulusan:
 * 1. Jika nilai ≥ 60 → Lulus
 * 2. Jika < 60 → Tidak Lulus
 */
public class PenentuanKelulusan {

    public static final String STATUS_LULUS = "Lulus";
    public static final String STATUS_TIDAK_LULUS = "Tidak Lulus";

    /**
     * Menentukan status kelulusan berdasarkan nilai akhir.
     *
     * @param nilaiAkhir nilai akhir mahasiswa (0-100)
     * @return status kelulusan ("Lulus" atau "Tidak Lulus"), 
     *         atau "INVALID" jika nilai tidak valid
     */
    public String tentukanKelulusan(double nilaiAkhir) {
        // Validasi nilai akhir
        if (nilaiAkhir < 0 || nilaiAkhir > 100) {
            return "INVALID";
        }

        if (nilaiAkhir >= 60) {
            return STATUS_LULUS;
        } else {
            return STATUS_TIDAK_LULUS;
        }
    }
}
