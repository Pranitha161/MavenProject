package com.app.process;

import java.io.IOException;
import java.util.logging.*;

public class LoggerExample {
    private static final Logger logger = Logger.getLogger(LoggerExample.class.getName());

    public static void main(String[] args) {
        try {
            // Create a FileHandler that writes log messages to app.log
            FileHandler fileHandler = new FileHandler("app.log", true); // true = append mode
            fileHandler.setFormatter(new SimpleFormatter()); // format log messages
            logger.addHandler(fileHandler);

            // Log messages at different levels
            logger.info("Application started");
            logger.warning("This is a warning");
            logger.severe("Critical error occurred");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

