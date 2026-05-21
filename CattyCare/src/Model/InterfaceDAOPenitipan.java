/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author AULIA
 */
import java.util.List;

public interface InterfaceDAOPenitipan {
    public void insert(ModelPenitipan penitipan);
    public void update(ModelPenitipan penitipan);
    public void delete(int id);
    public List<ModelPenitipan> getAll();
}