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
public class Brands {
    private int id;
    private String name;
    private int cityId; 

    public Brands(int id, String name, int cityId) {
        this.id = id;
        this.name = name;
        this.cityId = cityId;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getCityId() { return cityId; }
}
