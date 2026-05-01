package com.solvd.carrental;

import com.solvd.carrental.booking.Booking;
import com.solvd.carrental.client.Client;
import com.solvd.carrental.exception.ClientNotFoundException;
import com.solvd.carrental.exception.DatabaseConnectionException;
import com.solvd.carrental.personnel.Employee;
import com.solvd.carrental.base.Vehicle;
import com.solvd.carrental.interfaces.Payable;
import java.util.*;
import java.util.function.Predicate;

@jakarta.xml.bind.annotation.XmlRootElement(name = "carRentalCompany")

public class CarRentalCompany {

    private static final org.apache.logging.log4j.Logger logger = org.apache.logging.log4j.LogManager.getLogger(CarRentalCompany.class);

    private String name;
    private List<Employee> employees = new ArrayList<>();
    private Set<Vehicle> vehicles = new HashSet<>();
    private List<Client> clients = new ArrayList<>();
    private Map<String, Booking> bookings = new HashMap<>();

    public static final int MAX_RENTAL_DAYS = 30;

    static {
        logger.info("CarRentalCompany class loaded. Max rental days: " + MAX_RENTAL_DAYS);
    }

    public CarRentalCompany(String name) {
        this.name = name;
    }

    public CarRentalCompany() {
    }

    public void printVehicleDescription(Vehicle vehicle) {
        logger.info(vehicle.getDescription());
    }

    public void processPayment(Payable payable) {
        payable.pay();
    }

    public static String getDefaultCompanyName() {
        return "Car Rental Service";
    }

    public Client findClient(String name) {
        return clients.stream()
                .filter(client -> client.getFirstName().equals(name))
                .findFirst()
                .orElseThrow(() -> new ClientNotFoundException("Client " + name + " not found!"));
    }

    public void connectToDatabase() throws DatabaseConnectionException {
        throw new DatabaseConnectionException("Cannot connect to database!");
    }

    public void addClient(Client client) {
        clients.add(client);
        logger.info("Client added: " + client.getFirstName());
    }

    public void removeClient(Client client) {
        clients.remove(client);
        logger.info("Client removed: " + client.getFirstName());
    }

    public void printAllClients() {
        logger.info("Total clients: " + clients.size());
        clients.stream()
                .forEach(client -> logger.info("- " + client.getFirstName() + " " + client.getLastName()));
    }

    public Client getFirstClient() {
        if (clients.isEmpty()) {
            throw new ClientNotFoundException("No clients found!");
        }
        return clients.get(0);
    }

    public void printAllVehicles() {
        vehicles.stream()
                .forEach(vehicle -> logger.info("- " + vehicle.getBrand()));
    }

    public void printAllBookings() {
        bookings.entrySet().stream()
                .forEach(entry -> logger.info("Booking code: " + entry.getKey() + ", client: " + entry.getValue().getClient().getFirstName()));
    }

    public List<Vehicle> filterVehicles(Predicate<Vehicle> predicate) {
        return vehicles.stream()
                .filter(predicate)
                .collect(java.util.stream.Collectors.toList());
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }

    public void setVehicles(Set<Vehicle> vehicles) {
        this.vehicles = vehicles;
    }

    public void setClients(List<Client> clients) {
        this.clients = clients;
    }

    public void setBookings(Map<String, Booking> bookings) {
        this.bookings = bookings;
    }

    public String getName() {
        return name;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public Set<Vehicle> getVehicles() {
        return vehicles;
    }

    public List<Client> getClients() {
        return clients;
    }

    public Map<String, Booking> getBookings() {
        return bookings;
    }
}