/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package siakad;
import java.util.Scanner;
/**
 *
 * @author Nazwa Kania
 */
public class Siakad {
    // Data Mata Kuliah Default
    private static Matakuliah mk1 = new Matakuliah("IF101", "Pemrograman Dasar", 3);
    private static Matakuliah mk2 = new Matakuliah("IF102", "Pemrograman Berorientasi Objek", 3);
    private static Matakuliah mk3 = new Matakuliah("SI201", "Sistem Basis Data", 4);
    private static Matakuliah mk4 = new Matakuliah("IF103", "Struktur Data", 4);
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Mahasiswa[] data = new Mahasiswa[100];
        int jumlah = 0;

        // Tambahkan beberapa dosen default
        Dosen dsn1 = new DosenLB("Dr. Adinda Septi", "12345", "Sistem Informasi");
        Dosen dsn2 = new DosenTetap("Dr. Budi Rahman", "67890", "Sistem Informasi", "Tetap");
        Dosen dsn3 = new DosenLB("Dr. Andi Setiawan", "11223", "Teknik Informatika");
        Dosen dsn4 = new DosenTetap("Gia Yuliana", "99887", "Teknik Informatika", "Tetap"); 
        
        data[jumlah] = new MahasiswaReguler("242011019", "Andi Pratama", "Teknik Informatika", 3.65, dsn4);
        data[jumlah].tambahMatakuliah(mk1);
        data[jumlah].tambahMatakuliah(mk2);
        jumlah++;
        
        data[jumlah++] = new MahasiswaReguler("242011001", "Bayu Fauzan", "Sistem Informasi", 4.00, dsn2);
        data[jumlah++] = new MahasiswaReguler("242011002", "Nazwa Kania Maulani", "Teknik Informatika", 3.89, dsn3);

        int pilih;
        do {
            System.out.println("\n=== MENU SIAKAD ===");
            System.out.println("1. Daftar Mahasiswa");
            System.out.println("2. Cari Mahasiswa berdasarkan NIM");
            System.out.println("3. Hitung Rata-rata IPK");
            System.out.println("4. Ganti Dosen Wali");
            System.out.println("5. Tambah Mahasiswa Baru");
            System.out.println("6. Kelola KRS Mahasiswa"); // Menu baru
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            
            // Validasi input
            if (sc.hasNextInt()) {
                pilih = sc.nextInt();
                sc.nextLine(); // Membersihkan buffer
            } else {
                System.out.println("Pilihan harus berupa angka!");
                sc.nextLine(); // Membersihkan buffer
                pilih = -1; // Pilihan tidak valid
                continue;
            }


            switch (pilih) {
                case 1:
                    System.out.println("\n=== DAFTAR MAHASISWA ===");
                    for (int i = 0; i < jumlah; i++) {
                        data[i].tampilData();
                    }
                    break;

                case 2:
                    System.out.print("Masukkan NIM yang dicari: ");
                    String cariNim = sc.nextLine();
                    boolean ditemukan = false;
                    for (int i = 0; i < jumlah; i++) {
                        if (data[i].getNim().equals(cariNim)) {
                            data[i].tampilData();
                            ditemukan = true;
                            break;
                        }
                    }
                    if (!ditemukan) System.out.println("Data tidak ditemukan!");
                    break;

                case 3:
                    double totalIpk = 0;
                    for (int i = 0; i < jumlah; i++) totalIpk += data[i].getIpk();
                    // Menghindari pembagian dengan nol
                    if (jumlah > 0) {
                        System.out.printf("Rata-rata IPK: %.2f\n", (totalIpk / jumlah));
                    } else {
                        System.out.println("Tidak ada data mahasiswa.");
                    }
                    break;

                case 4:
                    System.out.print("Masukkan NIM mahasiswa yang akan diganti dosen wali: ");
                    String nimGanti = sc.nextLine();
                    boolean found = false;
                    for (int i = 0; i < jumlah; i++) {
                        if (data[i].getNim().equals(nimGanti)) {
                            System.out.print("Masukkan nama dosen wali baru: ");
                            String namaDsn = sc.nextLine();
                            // Menggunakan NIDN dan Status default untuk dosen baru
                            Dosen dosenBaru = new DosenTetap(namaDsn, "-", data[i].getProdi(), "Tidak Tetap");
                            data[i].setDosenWali(dosenBaru);
                            System.out.println("✅ Dosen wali berhasil diganti!");
                            found = true;
                            break;
                        }
                    }
                    if (!found) System.out.println("Mahasiswa tidak ditemukan!");
                    break;

                /*case 5:
                    if (jumlah >= data.length) {
                        System.out.println("❌ Kapasitas mahasiswa sudah penuh!");
                        break;
                    }
                    Mahasiswa mhsBaru = new MahasiswaReguler();
                    mhsBaru.inputData();

                    // Validasi NIM unik
                    boolean unik = true;
                    for (int i = 0; i < jumlah; i++) {
                        if (data[i].getNim().equals(mhsBaru.getNim())) {
                            unik = false;
                            break;
                        }
                    }

                    if (unik) {
                        System.out.print("Masukkan nama dosen wali: ");
                        String namaDsn = sc.nextLine();
                        Dosen dosenWali = new Dosen(namaDsn, "-", mhsBaru.getProdi(), "Tidak Tetap");
                        mhsBaru.setDosenWali(dosenWali);
                        data[jumlah++] = mhsBaru;
                        System.out.println("✅ Mahasiswa baru berhasil ditambahkan!");
                    } else {
                        System.out.println("❌ NIM sudah terdaftar, gagal menambah data!");
                    }
                    break;*/

                case 5: // Kelola KRS
                    kelolaKrs(sc, data, jumlah);
                    break;

                case 0:
                    System.out.println("Keluar dari program...");
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
            }
        } while (pilih != 0);
    }
    
    // Method untuk Kelola KRS Mahasiswa
    public static void kelolaKrs(Scanner sc, Mahasiswa[] data, int jumlah) {
        System.out.print("Masukkan NIM mahasiswa yang akan dikelola KRS-nya: ");
        String nimKrs = sc.nextLine();
        Mahasiswa mhsKrs = null;

        for (int i = 0; i < jumlah; i++) {
            if (data[i].getNim().equals(nimKrs)) {
                mhsKrs = data[i];
                break;
            }
        }

        if (mhsKrs == null) {
            System.out.println("❌ Mahasiswa tidak ditemukan!");
            return;
        }

        int krsPilih;
        do {
            System.out.println("\n=== KELOLA KRS MAHASISWA " + mhsKrs.getNama() + " ===");
            System.out.println("Total SKS Saat Ini: " + mhsKrs.hitungTotalSKS() + " / 24");
            System.out.println("1. Tambah Mata Kuliah ke KRS");
            System.out.println("2. Hapus Mata Kuliah dari KRS");
            System.out.println("3. Cek KRS");
            System.out.println("0. Kembali ke Menu Utama");
            System.out.print("Pilih menu KRS: ");
            
            if (sc.hasNextInt()) {
                krsPilih = sc.nextInt();
                sc.nextLine(); // Membersihkan buffer
            } else {
                System.out.println("Pilihan harus berupa angka!");
                sc.nextLine(); // Membersihkan buffer
                krsPilih = -1;
                continue;
            }


            switch (krsPilih) {
                case 1:
                    System.out.println("\n--- TAMBAH MATA KULIAH ---");
                    // Tampilkan daftar MK yang tersedia untuk mempermudah input
                    System.out.println("Daftar MK Tersedia:");
                    mk1.info();
                    mk2.info();
                    mk3.info();
                    mk4.info();
                    
                    System.out.print("Masukkan Kode MK yang akan ditambahkan: ");
                    String kodeTambah = sc.nextLine();
                    Matakuliah mkTambahan = null;

                    // Cari MK yang sesuai 
                    if (kodeTambah.equalsIgnoreCase(mk1.getKode_mk())) mkTambahan = mk1;
                    else if (kodeTambah.equalsIgnoreCase(mk2.getKode_mk())) mkTambahan = mk2;
                    else if (kodeTambah.equalsIgnoreCase(mk3.getKode_mk())) mkTambahan = mk3;
                    else if (kodeTambah.equalsIgnoreCase(mk4.getKode_mk())) mkTambahan = mk4;
                    // Tambahkan opsi untuk input manual
                    else {
                        System.out.print("Kode MK tidak ada di daftar. Masukkan Nama MK: ");
                        String namaMk = sc.nextLine();
                        
                        int sksBaru = -1;
                        do {
                            System.out.print("Masukkan SKS (1-6): ");
                            if (sc.hasNextInt()) {
                                sksBaru = sc.nextInt();
                            } else {
                                System.out.println("SKS harus berupa angka!");
                            }
                            sc.nextLine(); // Membersihkan buffer
                        } while (sksBaru < 1 || sksBaru > 6);
                        
                        mkTambahan = new Matakuliah(kodeTambah, namaMk, sksBaru);
                    }
                    
                    if (mkTambahan != null) {
                        mhsKrs.tambahMatakuliah(mkTambahan);
                    } else {
                         System.out.println("❌ Kode MK tidak valid atau tidak ditemukan!");
                    }
                    break;

                case 2:
                    System.out.println("\n--- HAPUS MATA KULIAH ---");
                    System.out.print("Masukkan Kode MK yang akan dihapus: ");
                    String kodeHapus = sc.nextLine();
                    mhsKrs.hapusMatakuliah(kodeHapus);
                    break;
                    
                case 3:
                    mhsKrs.tampilData(); // Tampilkan seluruh data Mahasiswa termasuk KRS
                    break;

                case 0:
                    System.out.println("Kembali...");
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
            }
        } while (krsPilih != 0);
    }
}