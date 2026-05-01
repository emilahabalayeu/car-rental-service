package com.solvd.carrental.xml;

import com.solvd.carrental.CarRentalCompany;
import com.solvd.carrental.booking.Booking;
import com.solvd.carrental.client.Client;
import com.solvd.carrental.enums.BookingStatus;
import com.solvd.carrental.enums.PaymentStatus;
import com.solvd.carrental.enums.VehicleType;
import com.solvd.carrental.vehicle.Car;
import com.solvd.carrental.vehicle.Engine;
import com.solvd.carrental.vehicle.Insurance;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;
import java.io.File;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * DOM parser for rental.xml
 *
 * XPaths to find elements:
 * 1. /carRentalCompany/name - company name
 * 2. /carRentalCompany/vehicles/car/brand - car brand
 * 3. /carRentalCompany/vehicles/car/available - car availability
 * 4. /carRentalCompany/clients/client/firstName - client first name
 * 5. /carRentalCompany/bookings/booking/rentalDays - booking rental days
 */
public class DomParser implements Parser {

    private static final org.apache.logging.log4j.Logger logger = org.apache.logging.log4j.LogManager.getLogger(DomParser.class);

    @Override
    public void parse(String filePath) {
        try {
            SchemaFactory schemaFactory = SchemaFactory.newInstance("http://www.w3.org/2001/XMLSchema");
            Schema schema = schemaFactory.newSchema(new File("src/main/resources/rental.xsd"));

            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setSchema(schema);

            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(new File(filePath));
            document.getDocumentElement().normalize();

            String companyName = document.getElementsByTagName("name").item(0).getTextContent();
            CarRentalCompany company = new CarRentalCompany(companyName);
            logger.info("Parsed company: " + companyName);

            NodeList carNodes = document.getElementsByTagName("car");
            List<Car> cars = new ArrayList<>();
            for (int i = 0; i < carNodes.getLength(); i++) {
                Element carElement = (Element) carNodes.item(i);
                String brand = carElement.getElementsByTagName("brand").item(0).getTextContent();
                String type = carElement.getElementsByTagName("type").item(0).getTextContent();
                boolean available = Boolean.parseBoolean(carElement.getElementsByTagName("available").item(0).getTextContent());
                String policyNumber = carElement.getElementsByTagName("policyNumber").item(0).getTextContent();

                Car car = new Car(type, brand, new Engine(100, 100), VehicleType.CAR);
                car.setAvailable(available);
                car.setInsurance(new Insurance(policyNumber, LocalDate.of(2025, 12, 31)));
                cars.add(car);
                logger.info("Parsed car: " + brand);
            }

            NodeList clientNodes = document.getElementsByTagName("client");
            List<Client> clients = new ArrayList<>();
            for (int i = 0; i < clientNodes.getLength(); i++) {
                Element clientElement = (Element) clientNodes.item(i);
                String firstName = clientElement.getElementsByTagName("firstName").item(0).getTextContent();
                String lastName = clientElement.getElementsByTagName("lastName").item(0).getTextContent();
                String type = clientElement.getElementsByTagName("type").item(0).getTextContent();
                Client client = new Client(firstName, lastName, type);
                clients.add(client);
                logger.info("Parsed client: " + firstName + " " + lastName);
            }

            NodeList bookingNodes = document.getElementsByTagName("booking");
            List<Booking> bookings = new ArrayList<>();
            for (int i = 0; i < bookingNodes.getLength(); i++) {
                Element bookingElement = (Element) bookingNodes.item(i);
                int rentalDays = Integer.parseInt(bookingElement.getElementsByTagName("rentalDays").item(0).getTextContent());
                BigDecimal rentalPrice = new BigDecimal(bookingElement.getElementsByTagName("rentalPrice").item(0).getTextContent());
                Booking booking = new Booking(clients.get(0), cars.get(0), rentalDays, BookingStatus.CONFIRMED, PaymentStatus.UNPAID);
                booking.setRentalPrice(rentalPrice);
                bookings.add(booking);
                logger.info("Parsed booking: " + rentalDays + " days, price: " + rentalPrice);
            }

            company.setClients(clients);
            logger.info("DOM parsing completed successfully!");

        } catch (Exception e) {
            logger.error("DOM parsing error: " + e.getMessage());
        }
    }
}
