 /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package siakad;

/**
 *
 * @author Nazwa Kania
 */
public class MahasiswaReguler extends Mahasiswa {
    int IdKategoriKelas;
    
    public MahasiswaReguler(String nim, String nama, String prodi, double ipk, Dosen dosenWali){
        super(nim, nama, prodi, ipk, dosenWali);
        setIdKategoriKelas (IdKategoriKelas);
    }
    
    public int getIdKategoriKelas(){
        return IdKategoriKelas;
    }
    
    public void setIdKategoriKelas(int IdKategoriKelas){
        this.IdKategoriKelas = IdKategoriKelas;
    }
    
    @Override
    public void tampilData() {
        System.out.println("-----------------------------------");
        System.out.println("NIM        : " + nim);
        System.out.println("Nama       : " + nama);
        System.out.println("Prodi      : " + prodi);
        System.out.println("IPK        : " + ipk);
        System.out.println("Dosen Wali : " + dosenWali.getNama()); 
        
        // Menampilkan KRS 
        System.out.println("\n[ Mata Kuliah Diambil (KRS) ]");
        if (jumlahKrs == 0) {
             System.out.println(" - Belum ada mata kuliah yang diambil.");
        } else {
            for (int i = 0; i < jumlahKrs; i++) {
                // Memanggil method info() dari Matakuliah
                System.out.print(" - ");
                krs[i].info(); 
            }
            System.out.println("Total SKS  : " + hitungTotalSKS());
        }
    }
}
