package com.mahasiswa.nilai;

import com.mahasiswa.nilai.input.InputData;
import com.mahasiswa.nilai.proses.ProsesNilai;

import java.util.Scanner;

/**
 * Main Application - Interface Aplikasi
 * 
 * Program Pengolahan Nilai Mahasiswa
 * - User menginputkan nilai mahasiswa berulang kali
 * - Program memvalidasi input
 * - Program menghitung nilai akhir
 * - Program menentukan grade & kelulusan dan menampilkannya ke layar
 * - Program mengelola proses secara berulang (loop menu)
 */
public class MainApp {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ProsesNilai prosesNilai = new ProsesNilai();
        boolean running = true;

        tampilkanHeader();

        while (running) {
            tampilkanMenu();
            System.out.print("Pilih menu: ");
            String pilihan = scanner.nextLine().trim();

            switch (pilihan) {
                case "1":
                    prosesInputDanHitung(scanner, prosesNilai);
                    break;
                case "2":
                    tampilkanInformasiBobot();
                    break;
                case "0":
                    running = false;
                    System.out.println("\nTerima kasih telah menggunakan program ini!");
                    System.out.println("Program selesai.\n");
                    break;
                default:
                    System.out.println("\n[ERROR] Pilihan tidak valid! Silakan pilih menu 0, 1, atau 2.\n");
                    break;
            }
        }

        scanner.close();
    }

    /**
     * Menampilkan header aplikasi.
     */
    private static void tampilkanHeader() {
        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║                                              ║");
        System.out.println("║   PROGRAM PENGOLAHAN NILAI MAHASISWA         ║");
        System.out.println("║   Sistem Penentuan Grade & Kelulusan         ║");
        System.out.println("║                                              ║");
        System.out.println("╚══════════════════════════════════════════════╝");
        System.out.println();
    }

    /**
     * Menampilkan menu utama.
     */
    private static void tampilkanMenu() {
        System.out.println("┌──────────────────────────────────────────────┐");
        System.out.println("│                 MENU UTAMA                   │");
        System.out.println("├──────────────────────────────────────────────┤");
        System.out.println("│  1. Input & Proses Nilai Mahasiswa           │");
        System.out.println("│  2. Lihat Informasi Bobot Penilaian          │");
        System.out.println("│  0. Keluar                                   │");
        System.out.println("└──────────────────────────────────────────────┘");
    }

    /**
     * Memproses input nilai dan menghitung hasilnya.
     */
    private static void prosesInputDanHitung(Scanner scanner, ProsesNilai prosesNilai) {
        System.out.println("\n── Input Nilai Mahasiswa ─────────────────────\n");

        // Menggunakan modul InputData melalui ProsesNilai
        InputData inputData = prosesNilai.getInputData();
        inputData.bacaInput(scanner);

        // Proses nilai
        double tugas = inputData.getNilaiTugas();
        double uts = inputData.getNilaiUts();
        double uas = inputData.getNilaiUas();

        System.out.println("\n── Detail Input ──────────────────────────────");
        System.out.printf("   Nilai Tugas : %.2f%n", tugas);
        System.out.printf("   Nilai UTS   : %.2f%n", uts);
        System.out.printf("   Nilai UAS   : %.2f%n", uas);

        boolean berhasil = prosesNilai.prosesNilai(tugas, uts, uas);

        if (berhasil) {
            System.out.println(prosesNilai.getHasilFormatted());
        } else {
            System.out.println("\n[ERROR] Terjadi kesalahan dalam pemrosesan nilai!\n");
        }
    }

    /**
     * Menampilkan informasi bobot penilaian.
     */
    private static void tampilkanInformasiBobot() {
        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║     INFORMASI BOBOT PENILAIAN        ║");
        System.out.println("╠══════════════════════════════════════╣");
        System.out.println("║  Tugas    : 30%                      ║");
        System.out.println("║  UTS      : 30%                      ║");
        System.out.println("║  UAS      : 40%                      ║");
        System.out.println("╠══════════════════════════════════════╣");
        System.out.println("║     KETENTUAN GRADE                  ║");
        System.out.println("╠══════════════════════════════════════╣");
        System.out.println("║  A  : Nilai Akhir >= 85              ║");
        System.out.println("║  B  : Nilai Akhir 70 - 84            ║");
        System.out.println("║  C  : Nilai Akhir 60 - 69            ║");
        System.out.println("║  D  : Nilai Akhir 50 - 59            ║");
        System.out.println("║  E  : Nilai Akhir < 50               ║");
        System.out.println("╠══════════════════════════════════════╣");
        System.out.println("║     KETENTUAN KELULUSAN              ║");
        System.out.println("╠══════════════════════════════════════╣");
        System.out.println("║  Lulus       : Nilai Akhir >= 60     ║");
        System.out.println("║  Tidak Lulus : Nilai Akhir < 60      ║");
        System.out.println("╚══════════════════════════════════════╝\n");
    }
}
