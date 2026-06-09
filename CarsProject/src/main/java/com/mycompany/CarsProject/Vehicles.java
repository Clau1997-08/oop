/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.CarsProject;
/**
 *
 * @author Claudia trejo
 * @author Valentina
 */
public class Vehicles {
    private  int id;
    private String plateNumber;
    private String model;
    private  int brandId; 
    private  int cityId;  

    public Vehicles(int id, String plateNumber, String model, int brandId, int cityId) {
        this.id = id;
        this.plateNumber = plateNumber;
        this.model = model;
        this.brandId = brandId;
        this.cityId = cityId;
    }

    public int getId() { return id; }
    public String getPlateNumber() { return plateNumber; }
    public void setPlateNumber(String plateNumber) { this.plateNumber = plateNumber; }
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    public int getBrandId() { return brandId; }
    public int getCityId() { return cityId; }
}
