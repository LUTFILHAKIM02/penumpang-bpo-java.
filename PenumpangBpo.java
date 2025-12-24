/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package penumpangbpo;

public class PenumpangBpo {

    public static void main(String[] args) {
        // TODO code application logic here
        
         InputPenumpang ip = new InputPenumpang();

        System.out.print("Masukkan Nama Penumpang : ");
        String nama = ip.input.nextLine();

        System.out.print("Masukkan No Tiket       : ");
        String noTiket = ip.input.nextLine();

        System.out.print("Jenis Penumpang (1=Reguler, 2=VIP): ");
        int pilihan = ip.input.nextInt();

        Penumpang p;

        if (pilihan == 1) {
            p = new PenumpangReguler(nama, noTiket);
            p.tampilkanData("Reguler");
        } else {
            p = new PenumpangVIP(nama, noTiket);
            p.tampilkanData("VIP");
        }
    }

    
}

