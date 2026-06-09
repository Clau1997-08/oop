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
public class Users {
    private int id;
    private String firstname;
    private String lastname;
    private String email;
    private int cityId; 

    public Users(int id, String firstname, String lastname, String email, int cityId) {
        this.id = id;
        this.firstname = firstname;
        this.lastname = lastname;
        this.email = email;
        this.cityId = cityId;
    }

    public int getId() { return id; }
    public String getFirstname() { return firstname; }
    public void setFirstname(String firstname) { this.firstname = firstname; }
    public String getLastname() { return lastname; }
    public void setLastname(String lastname) { this.lastname = lastname; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public int getCityId() { return cityId; }
}