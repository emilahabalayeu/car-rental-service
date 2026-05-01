package com.solvd.carrental.xml.dto;

import jakarta.xml.bind.annotation.XmlElement;

public class CarDto {
    private String brand;
    private String type;
    private boolean available;
    private InsuranceDto insurance;

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

    @XmlElement
    public InsuranceDto getInsurance() { return insurance; }
    public void setInsurance(InsuranceDto insurance) { this.insurance = insurance; }
}