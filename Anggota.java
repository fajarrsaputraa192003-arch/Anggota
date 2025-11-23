/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.manajemenperpustakaan;

/**
 *
 * @author Sani Rahmatani
 */
public class Anggota {
    // Atribut (Minimal 3)
    private String nim;
    private String nama;
    private String noTelepon;

    // Constructor
    public Anggota(String nim, String nama, String noTelepon) {
        this.nim = nim;
        this.nama = nama;
        this.noTelepon = noTelepon;
    }

    // Getter dan Setter
    public String getNama() {
        return nama;
    }
    // ... tambahkan getter/setter lainnya ...

    // Method Tambahan
    public void tampilkanInfoAnggota() {
        System.out.println("  NIM Anggota: " + nim);
        System.out.println("  Nama Anggota: " + nama);
    }
}
