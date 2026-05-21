/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author AULIA
 */
public class ModelPenitipan {
    private Integer id;
    private String nama_pemilik;
    private String nama_kucing;
    private String nomor_telepon;
    private Integer lama_penitipan;
    private Integer biaya;

    // Getter dan Setter
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getNama_pemilik() { return nama_pemilik; }
    public void setNama_pemilik(String nama_pemilik) { this.nama_pemilik = nama_pemilik; }

    public String getNama_kucing() { return nama_kucing; }
    public void setNama_kucing(String nama_kucing) { this.nama_kucing = nama_kucing; }

    public String getNomor_telepon() { return nomor_telepon; }
    public void setNomor_telepon(String nomor_telepon) { this.nomor_telepon = nomor_telepon; }

    public Integer getLama_penitipan() { return lama_penitipan; }
    public void setLama_penitipan(Integer lama_penitipan) { this.lama_penitipan = lama_penitipan; }

    public Integer getBiaya() { return biaya; }
    public void setBiaya(Integer biaya) { this.biaya = biaya; }
}