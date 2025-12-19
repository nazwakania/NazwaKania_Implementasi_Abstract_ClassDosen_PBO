/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package siakad;

/**
 *
 * @author Nazwa Kania
 */
public class DosenTetap extends Dosen {
    protected String nip;
    
    public DosenTetap(String nama, String nidn, String prodi, String nip){
        super(nama, nidn, prodi, "Tetap");
        this.nip = nip;
    }
    
    public String getNip(){
        return nip;
    }
    
    public void setNip(String nip){
        this.nip = nip;
    }
    
    @Override
    public void absen(){
        System.out.println("Absen Dosen " + this.nama + " sedang diproses (Parent Class).");
    }
}
