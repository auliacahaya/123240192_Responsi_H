/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author AULIA
 */
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DAOPenitipan implements InterfaceDAOPenitipan {
    Connection connection;

    public DAOPenitipan() {
        connection = Connector.Connect();
    }

    @Override
    public void insert(ModelPenitipan penitipan) {
        PreparedStatement statement = null;
        try {
            statement = connection.prepareStatement("INSERT INTO penitipan (nama_pemilik, nama_kucing, nomor_telepon, lama_penitipan, biaya) VALUES (?, ?, ?, ?, ?)");
            statement.setString(1, penitipan.getNama_pemilik());
            statement.setString(2, penitipan.getNama_kucing());
            statement.setString(3, penitipan.getNomor_telepon());
            statement.setInt(4, penitipan.getLama_penitipan());
            statement.setInt(5, penitipan.getBiaya());
            statement.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    @Override
    public void update(ModelPenitipan penitipan) {
        PreparedStatement statement = null;
        try {
            statement = connection.prepareStatement("UPDATE penitipan SET nama_pemilik=?, nama_kucing=?, nomor_telepon=?, lama_penitipan=?, biaya=? WHERE id=?");
            statement.setString(1, penitipan.getNama_pemilik());
            statement.setString(2, penitipan.getNama_kucing());
            statement.setString(3, penitipan.getNomor_telepon());
            statement.setInt(4, penitipan.getLama_penitipan());
            statement.setInt(5, penitipan.getBiaya());
            statement.setInt(6, penitipan.getId());
            statement.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    @Override
    public void delete(int id) {
        PreparedStatement statement = null;
        try {
            statement = connection.prepareStatement("DELETE FROM penitipan WHERE id=?");
            statement.setInt(1, id);
            statement.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    @Override
    public List<ModelPenitipan> getAll() {
        List<ModelPenitipan> listPenitipan = null;
        try {
            listPenitipan = new ArrayList<>();
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery("SELECT * FROM penitipan");
            while (resultSet.next()) {
                ModelPenitipan p = new ModelPenitipan();
                p.setId(resultSet.getInt("id"));
                p.setNama_pemilik(resultSet.getString("nama_pemilik"));
                p.setNama_kucing(resultSet.getString("nama_kucing"));
                p.setNomor_telepon(resultSet.getString("nomor_telepon"));
                p.setLama_penitipan(resultSet.getInt("lama_penitipan"));
                p.setBiaya(resultSet.getInt("biaya"));
                listPenitipan.add(p);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return listPenitipan;
    }
}