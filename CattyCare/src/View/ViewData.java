/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package View;

/**
 *
 * @author AULIA
 */
import Controller.ControllerPenitipan;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class ViewData extends JFrame {

    Integer baris;
    ControllerPenitipan controller;

    JLabel header = new JLabel("CattyCare - Aplikasi Penitipan Kucing");
    JTable table;
    DefaultTableModel tableModel;
    JScrollPane scrollPane;

    JLabel labelPemilik = new JLabel("Nama Pemilik");
    JLabel labelKucing = new JLabel("Nama Kucing");
    JLabel labelTelepon = new JLabel("Nomor Telepon");
    JLabel labelLama = new JLabel("Lama Penitipan (Hari)");
    
    JTextField inputPemilik = new JTextField();
    JTextField inputKucing = new JTextField();
    JTextField inputTelepon = new JTextField();
    JTextField inputLama = new JTextField();

    JButton tombolTambah = new JButton("Tambah");
    JButton tombolUpdate = new JButton("Ubah");
    JButton tombolDelete = new JButton("Hapus");
    JButton tombolClear = new JButton("Clear");

    public ViewData() {
        tableModel = new DefaultTableModel();
        table = new JTable(tableModel);
        scrollPane = new JScrollPane(table);

        setTitle("CattyCare");
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        setSize(900, 500);

        add(header);
        add(scrollPane);
        
        add(labelPemilik);
        add(inputPemilik);
        add(labelKucing);
        add(inputKucing);
        add(labelTelepon);
        add(inputTelepon);
        add(labelLama);
        add(inputLama);
        
        add(tombolTambah);
        add(tombolUpdate);
        add(tombolDelete);
        add(tombolClear);

        // Menata Layout UI
        header.setBounds(20, 10, 300, 24);
        scrollPane.setBounds(20, 40, 500, 400);
        
        labelPemilik.setBounds(540, 40, 150, 24);
        inputPemilik.setBounds(690, 40, 160, 24);
        
        labelKucing.setBounds(540, 70, 150, 24);
        inputKucing.setBounds(690, 70, 160, 24);
        
        labelTelepon.setBounds(540, 100, 150, 24);
        inputTelepon.setBounds(690, 100, 160, 24);
        
        labelLama.setBounds(540, 130, 150, 24);
        inputLama.setBounds(690, 130, 160, 24);
        
        tombolTambah.setBounds(540, 180, 140, 40);
        tombolUpdate.setBounds(710, 180, 140, 40);
        tombolClear.setBounds(540, 230, 140, 40);
        tombolDelete.setBounds(710, 230, 140, 40);

        controller = new ControllerPenitipan(this);
        controller.showAllPenitipan();

        // Event Listener ketika baris di tabel diklik
        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                super.mouseClicked(e);
                baris = table.getSelectedRow();
                fillFormFromTable();
            }
        });

        tombolTambah.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controller.insertPenitipan();
            }
        });

        tombolUpdate.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (baris != null) {
                    controller.updatePenitipan();
                } else {
                    JOptionPane.showMessageDialog(null, "Data belum dipilih.");
                }
            }
        });

        tombolDelete.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (baris != null) {
                    controller.deletePenitipan(baris);
                    baris = null;
                    clearForm();
                } else {
                    JOptionPane.showMessageDialog(null, "Data belum dipilih.");
                }
            }
        });

        tombolClear.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearForm();
                table.clearSelection();
                baris = null;
            }
        });
    }

    private void fillFormFromTable() {
        if (baris != null) {
            inputPemilik.setText(table.getValueAt(baris, 1).toString());
            inputKucing.setText(table.getValueAt(baris, 2).toString());
            inputTelepon.setText(table.getValueAt(baris, 3).toString());
            inputLama.setText(table.getValueAt(baris, 4).toString());
        }
    }

    private void clearForm() {
        inputPemilik.setText("");
        inputKucing.setText("");
        inputTelepon.setText("");
        inputLama.setText("");
    }

    public JTable getTablePenitipan() { return table; }
    public String getInputPemilik() { return inputPemilik.getText(); }
    public String getInputKucing() { return inputKucing.getText(); }
    public String getInputTelepon() { return inputTelepon.getText(); }
    public String getInputLama() { return inputLama.getText(); }

    public void clearInputFields() { clearForm(); }
}