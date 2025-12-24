/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package penumpangbpo;

/**
 *
 * @author Asus
 */
class PenumpangReguler extends Penumpang {

    public PenumpangReguler(String nama, String noTiket) {
        super(nama, noTiket);
    }

  
    public double hitungHargaTiket() {
        return 50000; // harga tiket reguler
    }
}
  