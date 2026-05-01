package com.solvd.carrental;

import com.solvd.carrental.booking.Booking;
import com.solvd.carrental.client.Address;
import com.solvd.carrental.client.BankDetails;
import com.solvd.carrental.client.Client;
import com.solvd.carrental.client.ContactInfo;
import com.solvd.carrental.enums.BookingStatus;
import com.solvd.carrental.enums.PaymentStatus;
import com.solvd.carrental.enums.VehicleType;
import com.solvd.carrental.exception.DatabaseConnectionException;
import com.solvd.carrental.interfaces.BookingFormatter;
import com.solvd.carrental.interfaces.PriceCalculator;
import com.solvd.carrental.interfaces.RentalValidator;
import com.solvd.carrental.personnel.Employee;
import com.solvd.carrental.vehicle.Car;
import com.solvd.carrental.vehicle.Engine;
import com.solvd.carrental.vehicle.Insurance;
import com.solvd.carrental.base.Vehicle;
import com.solvd.carrental.vehicle.Truck;
import com.solvd.carrental.xml.DomParser;
import com.solvd.carrental.xml.JacksonParser;
import com.solvd.carrental.xml.JaxbParser;
import com.solvd.carrental.xml.Parser;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.*;

public class Main {

    private static final org.apache.logging.log4j.Logger logger = org.apache.logging.log4j.LogManager.getLogger(Main.class);

    public static void main(String[] args) {

        Engine engine1 = new Engine(160, 130);
        Engine engine2 = new Engine(750, 900);

        Address address1 = new Address("Belveder", "Wasrzawa", "Poland");

        ContactInfo contactInfo1 = new ContactInfo("234 456 654", "ssfdf@mail.com");

        BankDetails bankDetails1 = new BankDetails("PKO BP", "123 000 234 955");

        Insurance insurance1 = new Insurance("345642", LocalDate.of(2025, 12, 31));

        Car car1 = new Car("Passenger car", "Toyota", engine1, VehicleType.CAR);
        car1.setAvailable(true);
        car1.setInsurance(insurance1);

        Truck truck1 = new Truck("Truck", "Iveco", engine2, VehicleType.TRUCK);

        Client client1 = new Client("Ivan", "Ivanov", "Individual client");
        client1.setAddress(address1);
        client1.setContactInfo(contactInfo1);
        client1.setBankDetails(bankDetails1);

        Employee employee1 = new Employee("Valentina", "Stepanova", "Accountant");
        employee1.setAddress(address1);
        employee1.setContactInfo(contactInfo1);
        employee1.setSalary(5000);

        Booking booking1 = new Booking(client1, car1, 7, BookingStatus.CONFIRMED, PaymentStatus.UNPAID);
        booking1.setBookingDate(LocalDate.now());
        booking1.setRentalPrice(new BigDecimal("500"));

        CarRentalCompany carRentalCompany1 = new CarRentalCompany("Pupkin Cars & Ko");

        List<Employee> employees = new ArrayList<>();
        employees.add(employee1);
        carRentalCompany1.setEmployees(employees);

        Set<Vehicle> vehicles = new HashSet<>();
        vehicles.add(car1);
        vehicles.add(truck1);
        carRentalCompany1.setVehicles(vehicles);

        List<Client> clients = new ArrayList<>();
        clients.add(client1);
        carRentalCompany1.setClients(clients);

        Map<String, Booking> bookings = new HashMap<>();
        bookings.put("0001", booking1);
        carRentalCompany1.setBookings(bookings);

        booking1.confirmBooking();

        carRentalCompany1.printVehicleDescription(car1);
        carRentalCompany1.printVehicleDescription(truck1);

        carRentalCompany1.processPayment(booking1);
        carRentalCompany1.processPayment(client1);

        carRentalCompany1.printAllClients();
        carRentalCompany1.printAllVehicles();
        carRentalCompany1.printAllBookings();
        logger.info("First client: " + carRentalCompany1.getFirstClient().getFirstName());

        Pair<String, Integer> rentalInfo = new Pair<>("Toyota", 7);
        logger.info("Rental info: " + rentalInfo);

        RentalRepository<Client> clientRepository = new RentalRepository<>();
        clientRepository.add(client1);
        logger.info("Repository size: " + clientRepository.size());
        logger.info("First in repository: " + clientRepository.get(0).getFirstName());

        BookingRecord bookingRecord = new BookingRecord(
                client1.getFirstName() + " " + client1.getLastName(),
                car1.getBrand(),
                7,
                BookingStatus.CONFIRMED.getDisplayName()
        );
        logger.info("Booking record: " + bookingRecord);

        // 3 кастомных лямбды
        RentalValidator<Vehicle> isAvailableValidator = vehicle -> vehicle.isAvailable();
        logger.info("Is car available: " + isAvailableValidator.validate(car1));

        PriceCalculator calculator = (days, pricePerDay) -> days * pricePerDay;
        logger.info("Total price: " + calculator.calculate(7, 100.0));

        BookingFormatter formatter = (clientName, vehicleBrand, days) ->
                "Booking: " + clientName + " rented " + vehicleBrand + " for " + days + " days";
        logger.info(formatter.format("Ivan Ivanov", "Toyota", 7));

        // 5 лямбд из java.util.function
        Predicate<Vehicle> hasInsurance = vehicle -> vehicle.getInsurance() != null;
        logger.info("Car has insurance: " + hasInsurance.test(car1));

        Function<Client, String> getFullName = client -> client.getFirstName() + " " + client.getLastName();
        logger.info("Full name: " + getFullName.apply(client1));

        Consumer<Booking> printBooking = booking -> logger.info("Booking for: " + booking.getClient().getFirstName());
        printBooking.accept(booking1);

        Supplier<String> defaultCompanyName = () -> CarRentalCompany.getDefaultCompanyName();
        logger.info("Default company: " + defaultCompanyName.get());

        BiFunction<Integer, Double, Double> totalPrice = (days, price) -> days * price;
        logger.info("Calculated price: " + totalPrice.apply(7, 100.0));

        // использование filterVehicles с лямбдой
        List<Vehicle> availableVehicles = carRentalCompany1.filterVehicles(vehicle -> vehicle.isAvailable());
        logger.info("Available vehicles: " + availableVehicles.size());

        // stream 6 - map + collect
        List<String> vehicleBrands = carRentalCompany1.getVehicles().stream()
                .map(Vehicle::getBrand)
                .collect(java.util.stream.Collectors.toList());
        logger.info("Vehicle brands: " + vehicleBrands);

        // stream 7 - count
        long availableCount = carRentalCompany1.getVehicles().stream()
                .filter(Vehicle::isAvailable)
                .count();
        logger.info("Available vehicles count: " + availableCount);

        // Runnable
        Runnable printCompanyInfo = () -> logger.info("Company: " + carRentalCompany1.getName());
        printCompanyInfo.run();

        ReflectionService reflectionService = new ReflectionService();
        reflectionService.printClassInfo(Booking.class);
        reflectionService.createObjectAndCallMethod();

        try {
            carRentalCompany1.connectToDatabase();
        } catch (DatabaseConnectionException e) {
            logger.error("Error: " + e.getMessage());
        } finally {
            logger.info("Database connection attempt finished.");
        }

        WordCounter wordCounter = new WordCounter();
        try {
            wordCounter.countUniqueWords();
        } catch (IOException e) {
            logger.error("Error reading file: " + e.getMessage());
        }

        SimpleThread simpleThread = new SimpleThread("SimpleThread-1");
        simpleThread.start();

        Thread runnableThread = new Thread(new RunnableThread("RunnableThread-1"));
        runnableThread.start();

        ConnectionPool pool = ConnectionPool.getInstance(5);

        ExecutorService executor = Executors.newFixedThreadPool(7);

        for (int i = 1; i <= 7; i++) {
            final int threadNum = i;
            executor.submit(() -> {
                try {
                    logger.info("Thread-" + threadNum + " waiting for connection...");
                    Connection connection = pool.getConnection();
                    connection.create();
                    Thread.sleep(2000);
                    pool.releaseConnection(connection);
                } catch (InterruptedException e) {
                    logger.error("Thread-" + threadNum + " interrupted");
                }
            });
        }

        executor.shutdown();

        ConnectionPool pool2 = ConnectionPool.getInstance(5);

        for (int i = 1; i <= 7; i++) {
            final int threadNum = i;
            CompletableFuture.runAsync(() -> {
                try {
                    logger.info("CompletableFuture Thread-" + threadNum + " waiting for connection...");
                    Connection connection = pool2.getConnection();
                    connection.create();
                    Thread.sleep(2000);
                    pool2.releaseConnection(connection);
                } catch (InterruptedException e) {
                    logger.error("CompletableFuture Thread-" + threadNum + " interrupted");
                }
            });
        }

        Parser domParser = new DomParser();
        domParser.parse("src/main/resources/rental.xml");

        Parser jaxbParser = new JaxbParser();
        jaxbParser.parse("src/main/resources/rental.xml");

        Parser jacksonParser = new JacksonParser();
        jacksonParser.parse("src/main/resources/rental.json");
    }
}
