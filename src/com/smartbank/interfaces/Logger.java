package com.smartbank.interfaces;

public interface Logger {
    default void logInfo(String message) {
        System.out.println("[INFO]: " + message);
    }

    static String format(String message) {
        return "[FORMATTED]: " + message;
    }
}