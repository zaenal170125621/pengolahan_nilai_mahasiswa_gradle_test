package com.mahasiswa.nilai.input;

import com.mahasiswa.nilai.validasi.ValidasiData;
import java.util.Scanner;

/**
 * Modul Input Data
 * 
 * Modul ini bertanggung jawab untuk mengelola input data nilai mahasiswa.
 * Modul ini memanggil modul ValidasiData untuk memvalidasi input.
 * Selama input tidak valid, user diminta untuk menginputkan data sampai benar.
 */
public class InputData {

    private final ValidasiData validasiData;
    private double nilaiTugas;
    private double nilaiUts;
    private double nilaiUas;

    public InputData() {
        this.validasiData = new ValidasiData();
    }

    /**
     * Constructor dengan dependency injection untuk ValidasiData.
     * Digunakan untuk memudahkan testing.
     *
     * @param validasiData instance ValidasiData yang akan digunakan
     */
    public InputData(ValidasiData validasiData) {
        this.validasiData = validasiData;
    }

    /**
     * Membaca input nilai dari user melalui Scanner.
     * Akan terus meminta input sampai data valid.
     *
     * @param scanner Scanner untuk membaca input
     * @return true jika berhasil mendapatkan input yang valid
     */
    public boolean bacaInput(Scanner scanner) {
        boolean valid = false;

        while (!valid) {
            try {
                System.out.print("Masukkan Nilai Tugas (0-100)  : ");
                nilaiTugas = Double.parseDouble(scanner.nextLine().trim());

                System.out.print("Masukkan Nilai UTS (0-100)    : ");
                nilaiUts = Double.parseDouble(scanner.nextLine().trim());

                System.out.print("Masukkan Nilai UAS (0-100)    : ");
                nilaiUas = Double.parseDouble(scanner.nextLine().trim());

                // Validasi menggunakan modul ValidasiData
                valid = validasiData.validasi(nilaiTugas, nilaiUts, nilaiUas);

                if (!valid) {
                    System.out.println("\n[ERROR] Data tidak valid! Pastikan:");
                    System.out.println("  - Semua nilai berada dalam rentang 0-100");
                    System.out.println("  - Tidak semua nilai bernilai 0");
                    System.out.println("Silakan input ulang.\n");
                }

            } catch (NumberFormatException e) {
                System.out.println("\n[ERROR] Input harus berupa angka! Silakan input ulang.\n");
            }
        }

        return true;
    }

    /**
     * Mengatur nilai secara langsung (untuk keperluan testing atau programmatic use).
     *
     * @param nilaiTugas nilai tugas
     * @param nilaiUts   nilai UTS
     * @param nilaiUas   nilai UAS
     * @return true jika data valid, false jika tidak
     */
    public boolean setNilai(double nilaiTugas, double nilaiUts, double nilaiUas) {
        if (validasiData.validasi(nilaiTugas, nilaiUts, nilaiUas)) {
            this.nilaiTugas = nilaiTugas;
            this.nilaiUts = nilaiUts;
            this.nilaiUas = nilaiUas;
            return true;
        }
        return false;
    }

    public double getNilaiTugas() {
        return nilaiTugas;
    }

    public double getNilaiUts() {
        return nilaiUts;
    }

    public double getNilaiUas() {
        return nilaiUas;
    }
}
