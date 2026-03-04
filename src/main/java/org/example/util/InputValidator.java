package org.example.util;

import org.example.exception.InvalidInputException;

public class InputValidator {
    public static void validateTitle(String title) throws InvalidInputException {

        if(title == null || title.trim().isEmpty()) {
            throw new InvalidInputException("Title cannot be empty.");
        }
    }

    public static void validateId(int id) throws InvalidInputException {

        if(id <= 0) {
            throw new InvalidInputException("Invalid task ID.");
        }
    }
}
