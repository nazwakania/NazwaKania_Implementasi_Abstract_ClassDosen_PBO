/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package siakad;

/**
 *
 * @author Nazwa Kania
 */
public class DosenLB extends Dosen {
    public DosenLB(String nama, String nidn, String prodi){
        super(nama, nidn, prodi, "Luar Biasa");
    }
    
    @Override
    public void absen(){
        System.out.println("Absen Dosen " + this.nama + " sedang diproses (Parent Class).");
    }
}
