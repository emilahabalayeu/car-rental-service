package com.solvd.carrental.xml.dto;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlElementWrapper;
import jakarta.xml.bind.annotation.XmlRootElement;
import java.util.List;

@XmlRootElement(name = "carRentalCompany")
public class CarRentalCompanyDto {

    private String name;
    private List<CarDto> cars;
    private List<ClientDto> clients;
    private List<BookingDto> bookings;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    @XmlElementWrapper(name = "vehicles")
    @XmlElement(name = "car")
    public List<CarDto> getCars() { return cars; }
    public void setCars(List<CarDto> cars) { this.cars = cars; }

    @XmlElementWrapper(name = "clients")
    @XmlElement(name = "client")
    public List<ClientDto> getClients() { return clients; }
    public void setClients(List<ClientDto> clients) { this.clients = clients; }

    @XmlElementWrapper(name = "bookings")
    @XmlElement(name = "booking")
    public List<BookingDto> getBookings() { return bookings; }
    public void setBookings(List<BookingDto> bookings) { this.bookings = bookings; }
}