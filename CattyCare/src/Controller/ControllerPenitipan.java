/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

/**
 *
 * @author AULIA
 */
import Model.*;
import View.ViewData;
import java.util.List;
import javax.swing.JOptionPane;

public class ControllerPenitipan {

    ViewData halamanTable;
    InterfaceDAOPenitipan daoPenitipan;
    List<ModelPenitipan> daftarPenitipan;

    public ControllerPenitipan(ViewData halamanTable) {
        this.halamanTable = halamanTable;
        this.daoPenitipan = new DAOPenitipan();
    }

    public void showAllPenitipan() {
        daftarPenitipan = daoPenitipan.getAll();
        ModelTable table = new ModelTable(daftarPenitipan);
        halamanTable.getTablePenitipan().setModel(table);
    }

    // Fungsi Kalkulasi Biaya Sesuai Aturan Responsi
    private int hitungBiaya(int lama) {
        if (lama <= 2) {
            return lama * 40000;
        } else {
            return (2 * 40000) + ((lama - 2) * 30000);
        }
    }

    public void insertPenitipan() {
        try {
            ModelPenitipan pBaru = new ModelPenitipan();

            String pemilik = halamanTable.getInputPemilik();
            String kucing = halamanTable.getInputKucing();
            String telepon = halamanTable.getInputTelepon();
            String lama = halamanTable.getInputLama();

            if (pemilik.isEmpty() || kucing.isEmpty() || telepon.isEmpty() || lama.isEmpty()) {
                throw new Exception("Semua field harus diisi!");
            }

            int lamaVal = Integer.parseInt(lama);
            if (lamaVal <= 0) {
                throw new Exception("Lama penitipan harus lebih dari 0 hari.");
            }

            pBaru.setNama_pemilik(pemilik);
            pBaru.setNama_kucing(kucing);
            pBaru.setNomor_telepon(telepon);
            pBaru.setLama_penitipan(lamaVal);
            pBaru.setBiaya(hitungBiaya(lamaVal));

            daoPenitipan.insert(pBaru);

            JOptionPane.showMessageDialog(null, "Data Penitipan Berhasil Ditambahkan");
            halamanTable.clearInputFields();
            showAllPenitipan();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Error: Lama penitipan harus berupa angka.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }

    public void updatePenitipan() {
        try {
            ModelPenitipan pEdit = new ModelPenitipan();

            Integer id = (int) halamanTable.getTablePenitipan().getValueAt(halamanTable.getTablePenitipan().getSelectedRow(), 0);
            String pemilik = halamanTable.getInputPemilik();
            String kucing = halamanTable.getInputKucing();
            String telepon = halamanTable.getInputTelepon();
            String lama = halamanTable.getInputLama();

            if (pemilik.isEmpty() || kucing.isEmpty() || telepon.isEmpty() || lama.isEmpty()) {
                throw new Exception("Semua field harus diisi!");
            }

            int lamaVal = Integer.parseInt(lama);
            if (lamaVal <= 0) {
                throw new Exception("Lama penitipan harus lebih dari 0 hari.");
            }

            pEdit.setId(id);
            pEdit.setNama_pemilik(pemilik);
            pEdit.setNama_kucing(kucing);
            pEdit.setNomor_telepon(telepon);
            pEdit.setLama_penitipan(lamaVal);
            pEdit.setBiaya(hitungBiaya(lamaVal));

            daoPenitipan.update(pEdit);

            JOptionPane.showMessageDialog(null, "Data Penitipan Berhasil Diubah");
            halamanTable.clearInputFields();
            showAllPenitipan();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Error: Lama penitipan harus berupa angka.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }

    public void deletePenitipan(Integer baris) {
        Integer id = (int) halamanTable.getTablePenitipan().getValueAt(baris, 0);
        String nama = halamanTable.getTablePenitipan().getValueAt(baris, 2).toString();

        int input = JOptionPane.showConfirmDialog(
                null,
                "Hapus data penitipan kucing \"" + nama + "\"?",
                "Hapus Penitipan",
                JOptionPane.YES_NO_OPTION
        );

        if (input == 0) {
            daoPenitipan.delete(id);
            JOptionPane.showMessageDialog(null, "Data Berhasil Dihapus");
            showAllPenitipan();
        }
    }
}