package com.solvd.carrental;

public class Connection {

    private static final org.apache.logging.log4j.Logger logger = org.apache.logging.log4j.LogManager.getLogger(Connection.class);

    private final int id;

    public Connection(int id) {
        this.id = id;
    }

    public void create() {
        logger.info("Connection-" + id + ": CREATE executed");
    }

    public void get() {
        logger.info("Connection-" + id + ": GET executed");
    }

    public void update() {
        logger.info("Connection-" + id + ": UPDATE executed");
    }

    public void delete() {
        logger.info("Connection-" + id + ": DELETE executed");
    }

    public int getId() {
        return id;
    }
}