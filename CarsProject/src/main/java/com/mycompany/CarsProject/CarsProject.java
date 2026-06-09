/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.CarsProject ;
/**
 *
 * @author Claudia trejo
 * @author Valentina
 */
import java.util.ArrayList;
import java.util.Scanner;

public class CarsProject  {

    static Scanner sc = new Scanner(System.in);

    // ==========================================
    // ALMACENAMIENTO CON ARRAYLISTS PARALELOS
    // ==========================================

    // Listas para CITIES
    static ArrayList<Integer> cityIds = new ArrayList<>();
    static ArrayList<String> cityNames = new ArrayList<>();
    static ArrayList<String> cityCountries = new ArrayList<>();
    static int nextCityId = 1;

    // Listas para USERS
    static ArrayList<Integer> userIds = new ArrayList<>();
    static ArrayList<String> userFirstnames = new ArrayList<>();
    static ArrayList<String> userLastnames = new ArrayList<>();
    static ArrayList<String> userEmails = new ArrayList<>();
    static ArrayList<Integer> userCityIds = new ArrayList<>(); 
    static int nextUserId = 1;

    // Listas para BRANDS
    static ArrayList<Integer> brandIds = new ArrayList<>();
    static ArrayList<String> brandNames = new ArrayList<>();
    static ArrayList<Integer> brandCityIds = new ArrayList<>(); 
    static int nextBrandId = 1;

    // Listas para VEHICLES
    static ArrayList<Integer> vehicleIds = new ArrayList<>();
    static ArrayList<String> vehiclePlates = new ArrayList<>();
    static ArrayList<String> vehicleModels = new ArrayList<>();
    static ArrayList<Integer> vehicleBrandIds = new ArrayList<>(); 
    static ArrayList<Integer> vehicleCityIds = new ArrayList<>();  
    static int nextVehicleId = 1;

    public static void main(String[] args) {
        int option;
        do {
            System.out.println("\n===== CARS PROJECT =====");
            System.out.println("1. Users");
            System.out.println("2. Cities");
            System.out.println("3. Brands");
            System.out.println("4. Vehicles");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            option = sc.nextInt();
            sc.nextLine(); 

            switch (option) {
                case 1: usersMenu(); break;
                case 2: citiesMenu(); break;
                case 3: brandsMenu(); break;
                case 4: vehiclesMenu(); break;
                case 5: System.out.println("Program closed."); break;
                default: System.out.println("Option not available.");
            }
        } while (option != 5);
    }

    // ==========================================
    // VALIDACIONES EXCLUSIVAS PARA CITIES
    // ==========================================
    private static boolean existsCityId(int id) {
        for (int i = 0; i < cityIds.size(); i++) {
            if (cityIds.get(i) == id) return true;
        }
        return false;
    }

    private static boolean existsCityName(String name) {
        for (int i = 0; i < cityNames.size(); i++) {
            if (cityNames.get(i).equalsIgnoreCase(name)) return true;
        }
        return false;
    }

    // ==========================================
    // MÓDULO: CITIES
    // ==========================================
    public static void citiesMenu() {
        int option;
        do {
            System.out.println("\n===== CITIES =====");
            System.out.println("1. Register City");
            System.out.println("2. List Cities");
            System.out.println("3. Search City by ID");
            System.out.println("4. Update City");
            System.out.println("5. Delete City");
            System.out.println("6. Back");
            System.out.print("Option: ");
            option = sc.nextInt(); sc.nextLine();

            switch (option) {
                case 1: registerCity(); break;
                case 2: listCities(); break;
                case 3: searchCity(); break;
                case 4: updateCity(); break;
                case 5: deleteCity(); break;
            }
        } while (option != 6);
    }

    public static void registerCity() {
    // 1. PEDIR EL ID POR TECLADO
    System.out.print("Enter City ID: ");
    int id = sc.nextInt();
    sc.nextLine(); // Limpiar el buffer del scanner

    // EVALUAR QUE EL ID NO SE REPISTA
    if (existsCityId(id)) {
        System.out.println("Error: City ID " + id + " is already registered. Choose another one.");
        return; // Cancela el registro y regresa al menú
    }

    // 2. PEDIR EL NOMBRE DE LA CIUDAD
    System.out.print("Enter City Name: ");
    String name = sc.nextLine();
    
    // EVALUAR QUE EL NOMBRE NO SE REPISTA
    if (existsCityName(name)) {
        System.out.println("Error: The city name '" + name + "' is already registered.");
        return; // Cancela el registro
    }

    // 3. PEDIR EL PAÍS
    System.out.print("Enter Country: ");
    String country = sc.nextLine();
    
    // Si todos los datos pasan las condiciones, creamos el objeto con el ID ingresado
    Cities nuevaCiudad = new Cities(id, name, country);
    
    // Guardamos los datos en nuestros ArrayLists Paralelos
    cityIds.add(nuevaCiudad.getId());
    cityNames.add(nuevaCiudad.getName());
    cityCountries.add(nuevaCiudad.getCountry());
    
    System.out.println("City registered successfully with ID " + id + ".");
    }

    public static void listCities() {
        if (cityIds.isEmpty()) { System.out.println("No cities registered."); return; }
        System.out.println("\nCity List:");
        for (int i = 0; i < cityIds.size(); i++) {
            System.out.println("ID: " + cityIds.get(i) + " | City: " + cityNames.get(i) + " | Country: " + cityCountries.get(i));
        }
    }

    public static void searchCity() {
        System.out.print("Enter City ID to search: ");
        int searchId = sc.nextInt(); sc.nextLine();
        int index = findCityIndexById(searchId);
        if (index != -1) {
            System.out.println("City found -> ID: " + cityIds.get(index) + " | Name: " + cityNames.get(index));
        } else {
            System.out.println("City not found.");
        }
    }

    public static void updateCity() {
        System.out.print("Enter City ID to update: ");
        int searchId = sc.nextInt(); sc.nextLine();
        int index = findCityIndexById(searchId);
        if (index != -1) {
            System.out.print("New city name: ");
            String newName = sc.nextLine();
            
            // VALIDACIÓN: Que no use el nombre de otra ciudad
            if (existsCityName(newName) && !cityNames.get(index).equalsIgnoreCase(newName)) {
                System.out.println("Error: Another city already has the name '" + newName + "'.");
                return;
            }

            System.out.print("New country: ");
            String newCountry = sc.nextLine();
            
            cityNames.set(index, newName);
            cityCountries.set(index, newCountry);
            System.out.println("City updated successfully.");
        } else {
            System.out.println("City not found.");
        }
    }

    public static void deleteCity() {
        System.out.print("Enter City ID to delete: ");
        int searchId = sc.nextInt(); sc.nextLine();
        int index = findCityIndexById(searchId);
        if (index != -1) {
            cityIds.remove(index);
            cityNames.remove(index);
            cityCountries.remove(index);
            System.out.println("City deleted.");
        } else {
            System.out.println("City not found.");
        }
    }

    private static int findCityIndexById(int id) {
        for (int i = 0; i < cityIds.size(); i++) {
            if (cityIds.get(i) == id) return i;
        }
        return -1;
    }

    // ==========================================
    // MÓDULO: USERS
    // ==========================================
    public static void usersMenu() {
        int option;
        do {
            System.out.println("\n===== USERS =====");
            System.out.println("1. Register User");
            System.out.println("2. List Users");
            System.out.println("3. Search User by ID");
            System.out.println("4. Update User");
            System.out.println("5. Delete User");
            System.out.println("6. Back");
            System.out.print("Option: ");
            option = sc.nextInt(); sc.nextLine();

            switch (option) {
                case 1: registerUser(); break;
                case 2: listUsers(); break;
                case 3: searchUser(); break;
                case 4: updateUser(); break;
                case 5: deleteUser(); break;
            }
        } while (option != 6);
    }

    public static void registerUser() {
        if (cityIds.isEmpty()) { System.out.println("Error: Register a City first."); return; }

        System.out.print("Enter first name: ");
        String fname = sc.nextLine();
        System.out.print("Enter last name: ");
        String lname = sc.nextLine();
        System.out.print("Enter email: ");
        String email = sc.nextLine();
        
        listCities();
        System.out.print("Select City ID (lives_in FK): ");
        int targetCityId = sc.nextInt(); sc.nextLine();

        if (findCityIndexById(targetCityId) == -1) {
            System.out.println("Invalid City ID. Registration aborted.");
            return;
        }

        Users nuevoUsuario = new Users(nextUserId, fname, lname, email, targetCityId);

        userIds.add(nuevoUsuario.getId());
        userFirstnames.add(nuevoUsuario.getFirstname());
        userLastnames.add(nuevoUsuario.getLastname());
        userEmails.add(nuevoUsuario.getEmail());
        userCityIds.add(nuevoUsuario.getCityId());
        
        nextUserId++;
        System.out.println("User registered successfully.");
    }

    public static void listUsers() {
        if (userIds.isEmpty()) { System.out.println("No users registered."); return; }
        System.out.println("\nUser List:");
        for (int i = 0; i < userIds.size(); i++) {
            System.out.println("ID: " + userIds.get(i) + " | Name: " + userFirstnames.get(i) + " " + userLastnames.get(i) + " | Email: " + userEmails.get(i));
        }
    }

    public static void searchUser() {
        System.out.print("Enter User ID to search: ");
        int searchId = sc.nextInt(); sc.nextLine();
        for (int i = 0; i < userIds.size(); i++) {
            if (userIds.get(i) == searchId) {
                System.out.println("User found -> " + userFirstnames.get(i) + " " + userLastnames.get(i));
                return;
            }
        }
        System.out.println("User not found.");
    }

    public static void updateUser() {
        System.out.print("Enter User ID to update: ");
        int searchId = sc.nextInt(); sc.nextLine();
        for (int i = 0; i < userIds.size(); i++) {
            if (userIds.get(i) == searchId) {
                System.out.print("New first name: ");
                userFirstnames.set(i, sc.nextLine());
                System.out.print("New last name: ");
                userLastnames.set(i, sc.nextLine());
                System.out.println("User updated.");
                return;
            }
        }
        System.out.println("User not found.");
    }

    public static void deleteUser() {
        System.out.print("Enter User ID to delete: ");
        int searchId = sc.nextInt(); sc.nextLine();
        for (int i = 0; i < userIds.size(); i++) {
            if (userIds.get(i) == searchId) {
                userIds.remove(i);
                userFirstnames.remove(i);
                userLastnames.remove(i);
                userEmails.remove(i);
                userCityIds.remove(i);
                System.out.println("User deleted.");
                return;
            }
        }
        System.out.println("User not found.");
    }

    // ==========================================
    // MÓDULO: BRANDS
    // ==========================================
    public static void brandsMenu() {
        int option;
        do {
            System.out.println("\n===== BRANDS =====");
            System.out.println("1. Register Brand");
            System.out.println("2. List Brands");
            System.out.println("3. Search Brand by ID");
            System.out.println("4. Update Brand");
            System.out.println("5. Delete Brand");
            System.out.println("6. Back");
            System.out.print("Option: ");
            option = sc.nextInt(); sc.nextLine();

            switch (option) {
                case 1: registerBrand(); break;
                case 2: listBrands(); break;
                case 3: searchBrand(); break;
                case 4: updateBrand(); break;
                case 5: deleteBrand(); break;
            }
        } while (option != 6);
    }

    public static void registerBrand() {
        if (cityIds.isEmpty()) { System.out.println("Error: Register a City first."); return; }

        System.out.print("Enter brand name: ");
        String bname = sc.nextLine();
        
        listCities();
        System.out.print("Select HQ City ID (city_id FK): ");
        int targetCityId = sc.nextInt(); sc.nextLine();

        if (findCityIndexById(targetCityId) == -1) {
            System.out.println("Invalid City ID. Registration aborted.");
            return;
        }

        Brands nuevaMarca = new Brands(nextBrandId, bname, targetCityId);

        brandIds.add(nuevaMarca.getId());
        brandNames.add(nuevaMarca.getName());
        brandCityIds.add(nuevaMarca.getCityId());
        
        nextBrandId++;
        System.out.println("Brand registered successfully.");
    }

    public static void listBrands() {
        if (brandIds.isEmpty()) { System.out.println("No brands registered."); return; }
        System.out.println("\nBrand List:");
        for (int i = 0; i < brandIds.size(); i++) {
            System.out.println("ID: " + brandIds.get(i) + " | Brand: " + brandNames.get(i));
        }
    }

    private static int findBrandIndexById(int id) {
        for (int i = 0; i < brandIds.size(); i++) {
            if (brandIds.get(i) == id) return i;
        }
        return -1;
    }

    public static void searchBrand() {
        System.out.print("Enter Brand ID to search: ");
        int searchId = sc.nextInt(); sc.nextLine();
        int index = findBrandIndexById(searchId);
        if (index != -1) {
            System.out.println("Brand found -> Name: " + brandNames.get(index));
        } else {
            System.out.println("Brand not found.");
        }
    }

    public static void updateBrand() {
        System.out.print("Enter Brand ID to update: ");
        int searchId = sc.nextInt(); sc.nextLine();
        int index = findBrandIndexById(searchId);
        if (index != -1) {
            System.out.print("New brand name: ");
            brandNames.set(index, sc.nextLine());
            System.out.println("Brand updated.");
        } else {
            System.out.println("Brand not found.");
        }
    }

    public static void deleteBrand() {
        System.out.print("Enter Brand ID to delete: ");
        int searchId = sc.nextInt(); sc.nextLine();
        int index = findBrandIndexById(searchId);
        if (index != -1) {
            brandIds.remove(index);
            brandNames.remove(index);
            brandCityIds.remove(index);
            System.out.println("Brand deleted.");
        } else {
            System.out.println("Brand not found.");
        }
    }

    // ==========================================
    // MÓDULO: VEHICLES
    // ==========================================
    public static void vehiclesMenu() {
        int option;
        do {
            System.out.println("\n===== VEHICLES =====");
            System.out.println("1. Register Vehicle");
            System.out.println("2. List Vehicles");
            System.out.println("3. Search Vehicle by ID");
            System.out.println("4. Update Vehicle");
            System.out.println("5. Delete Vehicle");
            System.out.println("6. Back");
            System.out.print("Option: ");
            option = sc.nextInt(); sc.nextLine();

            switch (option) {
                case 1: registerVehicle(); break;
                case 2: listVehicles(); break;
                case 3: searchVehicle(); break;
                case 4: updateVehicle(); break;
                case 5: deleteVehicle(); break;
            }
        } while (option != 6);
    }

    public static void registerVehicle() {
        if (brandIds.isEmpty() || cityIds.isEmpty()) { 
            System.out.println("Error: Must register at least one City and one Brand first."); 
            return; 
        }

        System.out.print("Enter plate number: ");
        String plate = sc.nextLine();
        System.out.print("Enter model name: ");
        String vmodel = sc.nextLine();

        listBrands();
        System.out.print("Select Brand ID (brand_id FK): ");
        int targetBrandId = sc.nextInt(); sc.nextLine();

        listCities();
        System.out.print("Select Current City ID (city_id FK): ");
        int targetCityId = sc.nextInt(); sc.nextLine();

        if (findBrandIndexById(targetBrandId) == -1 || findCityIndexById(targetCityId) == -1) {
            System.out.println("Invalid Brand or City ID. Registration aborted.");
            return;
        }

        Vehicles nuevoVehiculo = new Vehicles(nextVehicleId, plate, vmodel, targetBrandId, targetCityId);

        vehicleIds.add(nuevoVehiculo.getId());
        vehiclePlates.add(nuevoVehiculo.getPlateNumber());
        vehicleModels.add(nuevoVehiculo.getModel());
        vehicleBrandIds.add(nuevoVehiculo.getBrandId());
        vehicleCityIds.add(nuevoVehiculo.getCityId());
        
        nextVehicleId++;
        System.out.println("Vehicle registered successfully.");
    }

    public static void listVehicles() {
        if (vehicleIds.isEmpty()) { System.out.println("No vehicles registered."); return; }
        System.out.println("\nVehicle List:");
        for (int i = 0; i < vehicleIds.size(); i++) {
            System.out.println("ID: " + vehicleIds.get(i) + " | Plate: " + vehiclePlates.get(i) + " | Model: " + vehicleModels.get(i));
        }
    }

    public static void searchVehicle() {
        System.out.print("Enter Vehicle ID to search: ");
        int searchId = sc.nextInt(); sc.nextLine();
        for (int i = 0; i < vehicleIds.size(); i++) {
            if (vehicleIds.get(i) == searchId) {
                System.out.println("Vehicle found -> Plate: " + vehiclePlates.get(i) + " | Model: " + vehicleModels.get(i));
                return;
            }
        }
        System.out.println("Vehicle not found.");
    }

    public static void updateVehicle() {
        System.out.print("Enter Vehicle ID to update: ");
        int searchId = sc.nextInt(); sc.nextLine();
        for (int i = 0; i < vehicleIds.size(); i++) {
            if (vehicleIds.get(i) == searchId) {
                System.out.print("New plate number: ");
                vehiclePlates.set(i, sc.nextLine());
                System.out.print("New model name: ");
                vehicleModels.set(i, sc.nextLine());
                System.out.println("Vehicle updated.");
                return;
            }
        }
        System.out.println("Vehicle not found.");
    }

    public static void deleteVehicle() {
        System.out.print("Enter Vehicle ID to delete: ");
        int searchId = sc.nextInt(); sc.nextLine();
        for (int i = 0; i < vehicleIds.size(); i++) {
            if (vehicleIds.get(i) == searchId) {
                vehicleIds.remove(i);
                vehiclePlates.remove(i);
                vehicleModels.remove(i);
                vehicleBrandIds.remove(i);
                vehicleCityIds.remove(i);
                System.out.println("Vehicle deleted.");
                return;
            }
        }
        System.out.println("Vehicle not found.");
    }
}