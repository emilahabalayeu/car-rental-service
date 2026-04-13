package com.solvd.carrental.base;

import com.solvd.carrental.client.ContactInfo;
import com.solvd.carrental.interfaces.Contactable;

public abstract class Person implements Contactable {
    private static final org.apache.logging.log4j.Logger logger = org.apache.logging.log4j.LogManager.getLogger(Person.class);

    protected String firstName;
    protected String lastName;
    private ContactInfo contactInfo;

    public abstract String getRole();

    public Person(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    @Override
    public void contact() {
        logger.info("Contacting: " + firstName + " " + lastName);
    }

    public void setContactInfo(ContactInfo contactInfo) {
        this.contactInfo = contactInfo;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public ContactInfo getContactInfo() {
        return contactInfo;
    }
}
