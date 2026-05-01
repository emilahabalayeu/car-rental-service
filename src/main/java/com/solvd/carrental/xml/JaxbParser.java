package com.solvd.carrental.xml;

import com.solvd.carrental.xml.dto.CarRentalCompanyDto;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Unmarshaller;
import java.io.File;

public class JaxbParser implements Parser {

    private static final org.apache.logging.log4j.Logger logger = org.apache.logging.log4j.LogManager.getLogger(JaxbParser.class);

    @Override
    public void parse(String filePath) {
        try {
            JAXBContext context = JAXBContext.newInstance(CarRentalCompanyDto.class);
            Unmarshaller unmarshaller = context.createUnmarshaller();
            CarRentalCompanyDto company = (CarRentalCompanyDto) unmarshaller.unmarshal(new File(filePath));

            logger.info("JAXB parsed company: " + company.getName());
            company.getCars().forEach(car -> logger.info("JAXB parsed car: " + car.getBrand()));
            company.getClients().forEach(client -> logger.info("JAXB parsed client: " + client.getFirstName() + " " + client.getLastName()));
            company.getBookings().forEach(booking -> logger.info("JAXB parsed booking: " + booking.getRentalDays() + " days"));

            logger.info("JAXB parsing completed successfully!");
        } catch (Exception e) {
            logger.error("JAXB parsing error: " + e.getMessage());
        }
    }
}