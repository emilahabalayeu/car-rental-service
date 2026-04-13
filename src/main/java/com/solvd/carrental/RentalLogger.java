package com.solvd.carrental;

public class RentalLogger implements AutoCloseable {

    private static final org.apache.logging.log4j.Logger logger = org.apache.logging.log4j.LogManager.getLogger(RentalLogger.class);

    public RentalLogger() {
        logger.info("com.solvd.carrental.RentalLogger opened.");
    }

    public void log(String message) {
        logger.info("LOG: " + message);
    }

    @Override
    public void close() {
        logger.info("com.solvd.carrental.RentalLogger closed.");
    }
}