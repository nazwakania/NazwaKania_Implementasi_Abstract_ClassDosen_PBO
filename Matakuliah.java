/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package siakad;

/**
 *
 * @author Nazwa Kania
 */
public class Matakuliah {
    // Atribut
    private String kode_mk;
    private String nama_mk;
    private int sks;
    private int jumlah_sks; // Atribut ini tampaknya redundant, lebih baik pakai 'sks' saja.
                            // 'jumlah_sks' dihapus karena 'sks' sudah ada.

    // Constructor default
    public Matakuliah() {
        this.kode_mk = "IF000";
        this.nama_mk = "Belum Ditetapkan";
        this.sks = 0;
    }

    // Constructor berparameter
    public Matakuliah(String kode_mk, String nama_mk, int sks) {
        // Validasi SKS: 1-6 
        if (sks >= 1 && sks <= 6) {
            this.sks = sks;
        } else {
            System.out.println("❌ SKS harus antara 1 dan 6. SKS diatur ke 3 (default).");
            this.sks = 3;
        }
        
        // Validasi Kode MK: tidak boleh kosong
        if (kode_mk != null && !kode_mk.trim().isEmpty()) {
            this.kode_mk = kode_mk;
        } else {
            System.out.println("❌ Kode MK tidak boleh kosong. Diatur ke 'IF000'.");
            this.kode_mk = "IF000";
        }
        
        this.nama_mk = nama_mk;
    }

    // Getter
    public String getKode_mk() {
        return kode_mk;
    }

    public String getNama_mk() {
        return nama_mk;
    }

    public int getSks() {
        return sks;
    }

    // Setter 
    public void setSks(int sks) {
        if (sks >= 1 && sks <= 6) {
            this.sks = sks;
        } else {
            System.out.println("❌ Gagal set SKS. SKS harus antara 1 dan 6.");
        }
    }

    public void setKode_mk(String kode_mk) {
        // Validasi Kode MK: tidak boleh kosong
        if (kode_mk != null && !kode_mk.trim().isEmpty()) {
            this.kode_mk = kode_mk;
        } else {
            System.out.println("❌ Gagal set Kode MK. Kode MK tidak boleh kosong.");
        }
    }

    public void setNama_mk(String nama_mk) {
        this.nama_mk = nama_mk;
    }

    // Method info()
    public void info() {
        System.out.println(kode_mk + " - " + nama_mk + " (" + sks + " SKS)");
    }
}
