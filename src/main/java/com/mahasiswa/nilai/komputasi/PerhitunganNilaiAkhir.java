package com.mahasiswa.nilai.komputasi;

/**
 * Modul Perhitungan Nilai Akhir
 * 
 * Modul ini bertanggung jawab untuk menghitung nilai akhir mahasiswa
 * berdasarkan bobot yang telah ditentukan.
 * 
 * Bobot:
 * - Tugas : 30%
 * - UTS   : 30%
 * - UAS   : 40%
 * 
 * Aturan:
 * 1. nilai_akhir = (0.3 * tugas) + (0.3 * uts) + (0.4 * uas)
 * 2. Jika nilai tidak valid → return error (-1)
 * 3. Jika nilai akhir > 100 → dianggap error
 */
public class PerhitunganNilaiAkhir {

    private static final double BOBOT_TUGAS = 0.3;
    private static final double BOBOT_UTS = 0.3;
    private static final double BOBOT_UAS = 0.4;
    private static final double NILAI_ERROR = -1;

    /**
     * Menghitung nilai akhir berdasarkan bobot yang ditentukan.
     *
     * @param nilaiTugas nilai tugas (0-100)
     * @param nilaiUts   nilai UTS (0-100)
     * @param nilaiUas   nilai UAS (0-100)
     * @return nilai akhir, atau -1 jika terjadi error
     */
    public double hitungNilaiAkhir(double nilaiTugas, double nilaiUts, double nilaiUas) {
        // Validasi input: semua nilai harus dalam rentang 0-100
        if (nilaiTugas < 0 || nilaiTugas > 100) {
            return NILAI_ERROR;
        }
        if (nilaiUts < 0 || nilaiUts > 100) {
            return NILAI_ERROR;
        }
        if (nilaiUas < 0 || nilaiUas > 100) {
            return NILAI_ERROR;
        }

        double nilaiAkhir = (BOBOT_TUGAS * nilaiTugas) + (BOBOT_UTS * nilaiUts) + (BOBOT_UAS * nilaiUas);

        // Jika nilai akhir > 100, dianggap error
        if (nilaiAkhir > 100) {
            return NILAI_ERROR;
        }

        return nilaiAkhir;
    }

    /**
     * Mendapatkan bobot tugas.
     * @return bobot tugas
     */
    public double getBobotTugas() {
        return BOBOT_TUGAS;
    }

    /**
     * Mendapatkan bobot UTS.
     * @return bobot UTS
     */
    public double getBobotUts() {
        return BOBOT_UTS;
    }

    /**
     * Mendapatkan bobot UAS.
     * @return bobot UAS
     */
    public double getBobotUas() {
        return BOBOT_UAS;
    }
}
