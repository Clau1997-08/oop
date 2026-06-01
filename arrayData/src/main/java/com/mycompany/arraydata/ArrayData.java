/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.arraydata;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * @author Claudia
 */
// 1. Create a User class to replace parallel arrays
class User {
    private String identNumber;
    private String firstName;
    private String lastName;
    private String email;
    private int age;

    public User(String identNumber, String firstName, String lastName, String email, int age) {
        this.identNumber = identNumber;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.age = age;
    }

    // Getters and Setters
    public String getIdentNumber() { return identNumber; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    @Override
    public String toString() {
        return identNumber + " | " + firstName + " | " + lastName + " | " + email + " | " + age;
    }
}

public class ArrayData {

    public static void mainMenu() {
        System.out.print("\n::: MAIN MENU :::\n"
                + "[1]. Create/register users \n"
                + "[2]. List users \n"
                + "[3]. Search user \n"
                + "[4]. Update user \n"
                + "[5]. Delete user \n"
                + "[6]. Exit \n"
                + ".::: Press an option: ");
    }

    // Helper method to pause execution so users can read errors/success messages
    public static void pause(Scanner data) {
        System.out.println("\nPress Enter to return to the main menu...");
        data.nextLine();
    }

    public static void main(String[] args) {
        Scanner data = new Scanner(System.in);
        ArrayList<User> users = new ArrayList<>(); // Single source of truth
        boolean menu_status = true;

        while (menu_status) {
            mainMenu();
            
            // Fix input mismatch crash by reading option as String
            String optStr = data.nextLine().trim();
            int opt = 0;
            try {
                opt = Integer.parseInt(optStr);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number between 1 and 6.");
                continue;
            }

            switch (opt) {
                case 1:
                    System.out.println("\n::: REGISTER NEW USER :::");
                    System.out.println("User Nro.: " + (users.size() + 1));

                    System.out.print("Identification number: ");
                    String ident_number = data.nextLine().trim();

                    // Validation: ID Check
                    boolean idExists = false;
                    for (User u : users) {
                        if (u.getIdentNumber().equals(ident_number)) {
                            idExists = true;
                            break;
                        }
                    }
                    if (idExists) {
                        System.out.println("\n[ERROR] This identification number is already registered!");
                        pause(data);
                        break;
                    }

                    System.out.print("First name: ");
                    String firstname = data.nextLine().trim();
                    System.out.print("Last name: ");
                    String lastname = data.nextLine().trim();
                    System.out.print("Email: ");
                    String email = data.nextLine().trim();

                    // Validation: Email Check
                    boolean emailExists = false;
                    for (User u : users) {
                        if (u.getEmail().equalsIgnoreCase(email)) {
                            emailExists = true;
                            break;
                        }
                    }
                    if (emailExists) {
                        System.out.println("\n[ERROR] This email is already registered!");
                        pause(data);
                        break;
                    }

                    System.out.print("Age: ");
                    int age = 0;
                    try {
                        age = Integer.parseInt(data.nextLine().trim());
                    } catch (NumberFormatException e) {
                        System.out.println("\n[ERROR] Invalid age. User registration aborted.");
                        pause(data);
                        break;
                    }

                    // Add new User Object
                    users.add(new User(ident_number, firstname, lastname, email, age));
                    System.out.println("\nUser has been registered successfully !!!");
                    pause(data);
                    break;

                case 2:
                    System.out.println("\n::: LISTING USERS :::");
                    System.out.println("Total users: " + users.size());
                    if (users.isEmpty()) {
                        System.out.println("No users !!!");
                    } else {
                        for (int j = 0; j < users.size(); j++) {
                            System.out.println("User " + (j + 1) + ": " + users.get(j));
                        }
                    }
                    pause(data);
                    break;

                case 3:
                    System.out.println("\n::: SEARCH USER :::");
                    if (users.isEmpty()) {
                        System.out.println("No users registered yet. Cannot search.");
                        pause(data);
                        break;
                    }

                    System.out.print("[1]. Search by Identification\n[2]. Search by First Name\nChoose an option: ");
                    String searchOpt = data.nextLine().trim();

                    User foundUser = null;
                    if (searchOpt.equals("1")) {
                        System.out.print("Enter the Identification number to search: ");
                        String searchIdent = data.nextLine().trim();
                        for (User u : users) {
                            if (u.getIdentNumber().equals(searchIdent)) {
                                foundUser = u;
                                break;
                            }
                        }
                    } else if (searchOpt.equals("2")) {
                        System.out.print("Enter the First Name to search: ");
                        String searchName = data.nextLine().trim();
                        for (User u : users) {
                            if (u.getFirstName().equalsIgnoreCase(searchName)) {
                                foundUser = u;
                                break;
                            }
                        }
                    } else {
                        System.out.println("Invalid search option.");
                    }

                    if (foundUser != null) {
                        System.out.println("\n::: USER FOUND :::");
                        System.out.println("Identification : " + foundUser.getIdentNumber());
                        System.out.print("First Name     : " + foundUser.getFirstName() + "\n");
                        System.out.print("Last Name      : " + foundUser.getLastName() + "\n");
                        System.out.print("Email          : " + foundUser.getEmail() + "\n");
                        System.out.print("Age            : " + foundUser.getAge() + "\n");
                    } else {
                        System.out.println("\n[ERROR] User not found with the provided data.");
                    }
                    pause(data);
                    break;

                case 4:
                    System.out.println("\n::: UPDATE USER :::");
                    if (users.isEmpty()) {
                        System.out.println("No users registered yet. Cannot update.");
                        pause(data);
                        break;
                    }

                    System.out.print("Enter the Identification number of the user to update: ");
                    String updateIdent = data.nextLine().trim();
                    User updateTarget = null;

                    for (User u : users) {
                        if (u.getIdentNumber().equals(updateIdent)) {
                            updateTarget = u;
                            break;
                        }
                    }

                    if (updateTarget != null) {
                        System.out.println("\n::: CURRENT USER DATA :::");
                        System.out.println("1. First Name : " + updateTarget.getFirstName());
                        System.out.println("2. Last Name  : " + updateTarget.getLastName());
                        System.out.println("3. Email      : " + updateTarget.getEmail());
                        System.out.println("4. Age        : " + updateTarget.getAge());

                        System.out.print("\nEnter NEW First Name: ");
                        String newFirstName = data.nextLine().trim();
                        System.out.print("Enter NEW Last Name: ");
                        String newLastName = data.nextLine().trim();
                        System.out.print("Enter NEW Email: ");
                        String newEmail = data.nextLine().trim();

                        // Unique Email check for updates
                        boolean emailDuplicate = false;
                        for (User u : users) {
                            if (u != updateTarget && u.getEmail().equalsIgnoreCase(newEmail)) {
                                emailDuplicate = true;
                                break;
                            }
                        }

                        if (emailDuplicate) {
                            System.out.println("\n[ERROR] Update failed: This email is already in use.");
                            pause(data);
                            break;
                        }

                        System.out.print("Enter NEW Age: ");
                        try {
                            int newAge = Integer.parseInt(data.nextLine().trim());
                            updateTarget.setFirstName(newFirstName);
                            updateTarget.setLastName(newLastName);
                            updateTarget.setEmail(newEmail);
                            updateTarget.setAge(newAge);
                            System.out.println("\nUser information updated successfully !!!");
                        } catch (NumberFormatException e) {
                            System.out.println("\n[ERROR] Invalid Age format. Update aborted.");
                        }
                    } else {
                        System.out.println("\n[ERROR] User not found.");
                    }
                    pause(data);
                    break;

                case 5:
                    System.out.println("\n::: DELETE USER :::");
                    if (users.isEmpty()) {
                        System.out.println("No users registered yet. Cannot delete.");
                        pause(data);
                        break;
                    }

                    System.out.print("Enter the Identification number of the user to delete: ");
                    String deleteIdent = data.nextLine().trim();
                    User deleteTarget = null;

                    for (User u : users) {
                        if (u.getIdentNumber().equals(deleteIdent)) {
                            deleteTarget = u;
                            break;
                        }
                    }

                    if (deleteTarget != null) {
                        System.out.println("\nAre you sure you want to delete this user? (" 
                                + deleteTarget.getFirstName() + " " + deleteTarget.getLastName() + ")");
                        System.out.print("[1]. Yes, delete\n[2]. No, cancel\nChoose an option: ");
                        String confirm = data.nextLine().trim();

                        if (confirm.equals("1")) {
                            users.remove(deleteTarget); // Safe single removal
                            System.out.println("\nUser has been deleted successfully !!!");
                        } else {
                            System.out.println("\nDeletion canceled.");
                        }
                    } else {
                        System.out.println("\n[ERROR] User not found.");
                    }
                    pause(data);
                    break;

                case 6:
                    System.out.println("Bye, bye!");
                    menu_status = false;
                    break;

                default:
                    System.out.println("Invalid option. Try again.");
                    break;
            }
        }
        data.close();
    }
}