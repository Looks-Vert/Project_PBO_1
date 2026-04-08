/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Akademis;

public class MataKuliah {
    public String kode_mk;
    public String nama_mk;

    // Constructor untuk memudahkan pengisian data
    public MataKuliah(String kode, String nama) {
        this.kode_mk = kode;
        this.nama_mk = nama;
    }

    public void infoMataKuliah() {
        System.out.println("Kode MK: " + kode_mk);
        System.out.println("Nama MK: " + nama_mk);
    }
}
