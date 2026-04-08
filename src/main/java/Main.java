/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author LENOVO
 */
import Akademis.MataKuliah; // Mengimpor class dari package akademis

public class Main {
    public static void main(String[] args) {
        
        // 1. Memanggil dan menginstansiasi class Mahasiswa
        Mahasiswa mhs = new Mahasiswa("2410010355", "Lukman Nul Hakim", 3.75, 4);
        System.out.println("=== Data Mahasiswa ===");
        mhs.infoMahasiswa();

        System.out.println("-----------------------");

        // 2. Memanggil dan menginstansiasi class Mata Kuliah dari package akademis
        MataKuliah mk = new MataKuliah("IF101", "Pemrograman Berorientasi Objek");
        System.out.println("=== Data Mata Kuliah ===");
        mk.infoMataKuliah();
    }
}
