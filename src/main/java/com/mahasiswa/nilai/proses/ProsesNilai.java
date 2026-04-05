package com.mahasiswa.nilai.proses;

import com.mahasiswa.nilai.input.InputData;
import com.mahasiswa.nilai.komputasi.PerhitunganNilaiAkhir;
import com.mahasiswa.nilai.komputasi.PenentuanGrade;
import com.mahasiswa.nilai.komputasi.PenentuanKelulusan;

/**
 * Modul Utama Pemrosesan Pengolahan Nilai
 * 
 * Modul ini merupakan modul koordinator yang memanggil semua modul terisolasi:
 * - InputData (untuk mengelola input)
 * - PerhitunganNilaiAkhir (untuk menghitung nilai akhir)
 * - PenentuanGrade (untuk menentukan grade)
 * - PenentuanKelulusan (untuk menentukan status kelulusan)
 * 
 * Modul ini dikembalikan nilainya ke MainApp sebagai interface aplikasi.
 */
public class ProsesNilai {

    private final InputData inputData;
    private final PerhitunganNilaiAkhir perhitunganNilaiAkhir;
    private final PenentuanGrade penentuanGrade;
    private final PenentuanKelulusan penentuanKelulusan;

    private double nilaiAkhir;
    private String grade;
    private String statusKelulusan;

    /**
     * Constructor default yang membuat semua modul baru.
     */
    public ProsesNilai() {
        this.inputData = new InputData();
        this.perhitunganNilaiAkhir = new PerhitunganNilaiAkhir();
        this.penentuanGrade = new PenentuanGrade();
        this.penentuanKelulusan = new PenentuanKelulusan();
    }

    /**
     * Constructor dengan dependency injection untuk semua modul.
     * Digunakan untuk memudahkan testing.
     */
    public ProsesNilai(InputData inputData, PerhitunganNilaiAkhir perhitunganNilaiAkhir,
                       PenentuanGrade penentuanGrade, PenentuanKelulusan penentuanKelulusan) {
        this.inputData = inputData;
        this.perhitunganNilaiAkhir = perhitunganNilaiAkhir;
        this.penentuanGrade = penentuanGrade;
        this.penentuanKelulusan = penentuanKelulusan;
    }

    /**
     * Memproses nilai berdasarkan input yang sudah tersedia di InputData.
     * Memanggil modul perhitungan, grade, dan kelulusan secara berurutan.
     *
     * @param nilaiTugas nilai tugas
     * @param nilaiUts   nilai UTS
     * @param nilaiUas   nilai UAS
     * @return true jika proses berhasil, false jika terjadi error
     */
    public boolean prosesNilai(double nilaiTugas, double nilaiUts, double nilaiUas) {
        // Hitung nilai akhir
        nilaiAkhir = perhitunganNilaiAkhir.hitungNilaiAkhir(nilaiTugas, nilaiUts, nilaiUas);

        if (nilaiAkhir == -1) {
            grade = "INVALID";
            statusKelulusan = "INVALID";
            return false;
        }

        // Tentukan grade
        grade = penentuanGrade.tentukanGrade(nilaiAkhir);

        // Tentukan kelulusan
        statusKelulusan = penentuanKelulusan.tentukanKelulusan(nilaiAkhir);

        return true;
    }

    /**
     * Mendapatkan InputData untuk digunakan oleh MainApp.
     */
    public InputData getInputData() {
        return inputData;
    }

    public double getNilaiAkhir() {
        return nilaiAkhir;
    }

    public String getGrade() {
        return grade;
    }

    public String getStatusKelulusan() {
        return statusKelulusan;
    }

    /**
     * Mengembalikan hasil pengolahan dalam bentuk String yang terformat.
     */
    public String getHasilFormatted() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n╔══════════════════════════════════════╗\n");
        sb.append("║       HASIL PENGOLAHAN NILAI         ║\n");
        sb.append("╠══════════════════════════════════════╣\n");
        sb.append(String.format("║  Nilai Akhir     : %-17.2f║\n", nilaiAkhir));
        sb.append(String.format("║  Grade           : %-17s║\n", grade));
        sb.append(String.format("║  Status          : %-17s║\n", statusKelulusan));
        sb.append("╚══════════════════════════════════════╝\n");
        return sb.toString();
    }
}
