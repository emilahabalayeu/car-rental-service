package com.solvd.carrental;

import com.solvd.carrental.annotations.RentalInfo;

import java.lang.reflect.*;

public class ReflectionService {

    private static final org.apache.logging.log4j.Logger logger = org.apache.logging.log4j.LogManager.getLogger(CarRentalCompany.class);

    public void printClassInfo(Class<?> clazz) {
        logger.info("\n=== Reflection info for: " + clazz.getSimpleName() + " ===");

        logger.info("Fields:");
        for (Field field : clazz.getDeclaredFields()) {
            logger.info("  " + Modifier.toString(field.getModifiers()) + " " + field.getType().getSimpleName() + " " + field.getName());
        }

        logger.info("Constructors:");
        for (Constructor<?> constructor : clazz.getDeclaredConstructors()) {
            logger.info("  " + constructor.getName() + " params: " + constructor.getParameterCount());
        }

        logger.info("Methods:");
        for (Method method : clazz.getDeclaredMethods()) {
            logger.info("  " + Modifier.toString(method.getModifiers()) + " " + method.getReturnType().getSimpleName() + " " + method.getName());
        }

        if (clazz.isAnnotationPresent(RentalInfo.class)) {
            RentalInfo annotation = clazz.getAnnotation(RentalInfo.class);
            logger.info("Annotation @RentalInfo: description=" + annotation.description() + ", author=" + annotation.author());
        }
    }

    public void createObjectAndCallMethod() {
        try {
            Class<?> clazz = Class.forName("com.solvd.carrental.client.Client");
            Constructor<?> constructor = clazz.getDeclaredConstructor(String.class, String.class, String.class);
            Object client = constructor.newInstance("John", "Doe", "Individual");
            Method method = clazz.getDeclaredMethod("getRole");
            Object result = method.invoke(client);
            logger.info("Created object via reflection, getRole() = " + result);
        } catch (Exception e) {
            logger.info("Reflection error: " + e.getMessage());
        }
    }
}