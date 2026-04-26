package com.solvd.carrental;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class ConnectionPool {

    private static final org.apache.logging.log4j.Logger logger = org.apache.logging.log4j.LogManager.getLogger(ConnectionPool.class);

    private static volatile ConnectionPool instance;
    private final BlockingQueue<Connection> connections;

    private ConnectionPool(int size) {
        connections = new ArrayBlockingQueue<>(size);
        for (int i = 0; i < size; i++) {
            connections.add(new Connection(i + 1));
        }
        logger.info("ConnectionPool created with " + size + " connections");
    }

    public static ConnectionPool getInstance(int size) {
        if (instance == null) {
            synchronized (ConnectionPool.class) {
                if (instance == null) {
                    instance = new ConnectionPool(size);
                }
            }
        }
        return instance;
    }

    public Connection getConnection() throws InterruptedException {
        Connection connection = connections.take();
        logger.info("Connection-" + connection.getId() + " taken");
        return connection;
    }

    public void releaseConnection(Connection connection) {
        connections.offer(connection);
        logger.info("Connection-" + connection.getId() + " released");
    }
}