
package com.practice.algorithms;

import org.apache.log4j.Logger;

public class LoggerTest {
    private static final Logger logger = Logger.getLogger(LoggerTest.class);
    public static void main(String[] args) {
        logger.trace("TRACE message");
        logger.debug("DEBUG message");
        logger.info("INFO message");
        logger.warn("WARN message");
        logger.error("ERROR message");
        logger.fatal("FATAL message");

        System.out.println("Application executed successfully");
    }
}