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
public abstract class Mahasiswa {
    protected String nim;
    protected String nama;
    protected String prodi;
    protected double ipk;
    protected Dosen dosenWali;
    
    // Tambahan untuk KRS 
    protected Matakuliah[] krs;
    protected int jumlahKrs; // Jumlah MK yang sudah diambil

    // Constructor default
    public Mahasiswa() {
        this.nim = "-";
        this.nama = "-";
        this.prodi = "-";
        this.ipk = 0.0;
        this.dosenWali = new DosenTetap("Belum Ada", "-", "-", "-");
        this.krs = new Matakuliah[10]; // Maksimal 10 mata kuliah
        this.jumlahKrs = 0;
    }

    // Constructor overloading yang digunakan di Siakad.java
    public Mahasiswa(String nim, String nama, String prodi, double ipk, Dosen dosenWali) {
        this.nim = nim;
        this.nama = nama;
        this.prodi = prodi;
        this.ipk = ipk;
        this.dosenWali = dosenWali;
        this.krs = new Matakuliah[10]; // Maksimal 10 mata kuliah
        this.jumlahKrs = 0;
    }
    
    // Getter
    public String getNim(){
        return nim;
    }
    public String getNama(){
        return nama;
    }
    
    public String getProdi(){
        return prodi;
    }
    
    public double getIpk(){
        return ipk;
    }
    
    public Dosen getDosenWali(){
        return dosenWali;
    }
    
    // Getter tambahan untuk KRS
    public Matakuliah[] getKrs() {
        return krs;
    }

    public int getJumlahKrs() {
        return jumlahKrs;
    }
    
    // Setter
    public void setNama(String nama){
        this.nama = nama;
    }
    
    public void setProdi(String prodi){
        this.prodi = prodi;
    }
    
    public void setIpk(double ipk){
        // Menerapkan validasi tambahan IPK 0.0 - 4.0
        if (ipk >= 0.0 && ipk <= 4.0) {
            this.ipk = ipk;
        } else {
            System.out.println("❌ Gagal set IPK. IPK harus antara 0.0 dan 4.0.");
        }
    }
    
    public void setDosenWali(Dosen dosenWali){
        this.dosenWali = dosenWali;
    }
    
    // Method untuk menambah Mata Kuliah ke KRS 
    public boolean tambahMatakuliah(Matakuliah mk) {
        int totalSksSaatIni = hitungTotalSKS();
        // Cek apakah array KRS penuh
        if (jumlahKrs >= krs.length) {
            System.out.println("❌ Gagal menambah MK. KRS sudah penuh.");
            return false;
        }
        // Cek Batasan SKS Maksimal 24
        final int MAX_SKS = 24; 
        if (totalSksSaatIni + mk.getSks() > MAX_SKS) {
            System.out.println("❌ Gagal menambah MK. Total SKS akan melebihi batas " + MAX_SKS + " SKS.");
            return false;
        }
        // Cek Duplikasi Kode MK
        for (int i = 0; i < jumlahKrs; i++) {
            if (krs[i].getKode_mk().equals(mk.getKode_mk())) {
                System.out.println("❌ Gagal menambah MK. Kode MK " + mk.getKode_mk() + " sudah terdaftar di KRS.");
                return false;
            }
        }
        
        // Tambahkan MK
        krs[jumlahKrs++] = mk;
        System.out.println("✅ Mata Kuliah " + mk.getNama_mk() + " berhasil ditambahkan.");
        return true;
    }

    // Method untuk menghapus Mata Kuliah dari KRS 
    public boolean hapusMatakuliah(String kode) {
        for (int i = 0; i < jumlahKrs; i++) {
            if (krs[i].getKode_mk().equals(kode)) {
                // Geser elemen setelah yang dihapus
                for (int j = i; j < jumlahKrs - 1; j++) {
                    krs[j] = krs[j+1];
                }
                krs[--jumlahKrs] = null; // Set elemen terakhir yang digeser menjadi null
                System.out.println("✅ Mata Kuliah dengan kode " + kode + " berhasil dihapus dari KRS.");
                return true;
            }
        }
        System.out.println("❌ Mata Kuliah dengan kode " + kode + " tidak ditemukan di KRS.");
        return false;
    }
    
    // Method untuk menghitung total SKS
    public int hitungTotalSKS() {
        int total = 0;
        for (int i = 0; i < jumlahKrs; i++) {
            total += krs[i].getSks();
        }
        return total;
    }

    // Method input data mahasiswa
    void inputData() {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan NIM     : ");
        nim = input.nextLine();

        System.out.print("Masukkan Nama    : ");
        nama = input.nextLine();

        System.out.print("Masukkan Prodi   : ");
        prodi = input.nextLine();
        
        do {
            System.out.print("Masukkan IPK (0.0 - 4.0): ");
            String ipkStr = input.next().replace(",", "."); 

            try {
                ipk = Double.parseDouble(ipkStr); // ubah string ke double
                // Menerapkan validasi tambahan IPK 0.0 - 4.0 
                if (ipk < 0.0 || ipk > 4.0) {
                    System.out.println("❌ IPK harus antara 0.0 dan 4.0!");
                }
            } catch (NumberFormatException e) {
                System.out.println("❌ Format IPK tidak valid! Contoh: 3.75");
                ipk = -1; // supaya perulangan ulang
            }
            input.nextLine(); // Membersihkan buffer
        } while (ipk < 0.0 || ipk > 4.0);
    }
    
    // Method tampil data mahasiswa (termasuk KRS)
    abstract void tampilData();
}