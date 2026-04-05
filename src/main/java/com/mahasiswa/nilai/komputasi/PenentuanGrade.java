package com.mahasiswa.nilai.komputasi;

/**
 * Modul Penentuan Grade
 * 
 * Modul ini bertanggung jawab untuk menentukan grade mahasiswa
 * berdasarkan nilai akhir yang telah dihitung.
 * 
 * Aturan penentuan grade:
 * 1. Jika nilai ≥ 85 → A
 * 2. Jika 70–84 → B
 * 3. Jika 60–69 → C
 * 4. Jika 50–59 → D
 * 5. Jika < 50 → E
 */
public class PenentuanGrade {

    /**
     * Menentukan grade berdasarkan nilai akhir.
     *
     * @param nilaiAkhir nilai akhir mahasiswa (0-100)
     * @return grade (A, B, C, D, atau E), atau "INVALID" jika nilai tidak valid
     */
    public String tentukanGrade(double nilaiAkhir) {
        // Validasi nilai akhir
        if (nilaiAkhir < 0 || nilaiAkhir > 100) {
            return "INVALID";
        }

        if (nilaiAkhir >= 85) {
            return "A";
        } else if (nilaiAkhir >= 70) {
            return "B";
        } else if (nilaiAkhir >= 60) {
            return "C";
        } else if (nilaiAkhir >= 50) {
            return "D";
        } else {
            return "E";
        }
    }
}
