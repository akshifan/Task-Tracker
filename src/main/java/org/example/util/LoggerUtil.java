package org.example.util;

import java.util.logging.FileHandler;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

public class LoggerUtil {
    public static Logger logger = Logger.getLogger("TodoLogger");

    static {

        try {

            FileHandler fileHandler = new FileHandler("todo-log.txt", true);

            fileHandler.setFormatter(new SimpleFormatter());

            logger.addHandler(fileHandler);

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}
