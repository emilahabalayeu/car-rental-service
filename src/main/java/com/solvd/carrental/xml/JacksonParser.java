package com.solvd.carrental.xml;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.solvd.carrental.xml.dto.CarRentalCompanyDto;
import java.io.File;

public class JacksonParser implements Parser {

    private static final org.apache.logging.log4j.Logger logger = org.apache.logging.log4j.LogManager.getLogger(JacksonParser.class);

    @Override
    public void parse(String filePath) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            CarRentalCompanyDto company = mapper.readValue(new File(filePath), CarRentalCompanyDto.class);

            logger.info("Jackson parsed company: " + company.getName());
            company.getCars().forEach(car -> logger.info("Jackson parsed car: " + car.getBrand()));
            company.getClients().forEach(client -> logger.info("Jackson parsed client: " + client.getFirstName() + " " + client.getLastName()));
            company.getBookings().forEach(booking -> logger.info("Jackson parsed booking: " + booking.getRentalDays() + " days"));

            logger.info("Jackson parsing completed successfully!");
        } catch (Exception e) {
            logger.error("Jackson parsing error: " + e.getMessage());
        }
    }
}