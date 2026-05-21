/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author AULIA
 */
public class CattyCare {
    private int id;
    private String ownerName;
    private String catName;
    private String phone;
    private int duration;
    private int totalCost;

    public CattyCare(int id, String ownerName, String catName,
            String phone, int duration, int totalCost) {

        this.id = id;
        this.ownerName = ownerName;
        this.catName = catName;
        this.phone = phone;
        this.duration = duration;
        this.totalCost = totalCost;
    }

    public int getId() {
        return id;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getCatName() {
        return catName;
    }

    public String getPhone() {
        return phone;
    }
}