package org.fraydev.querymanagement.infraestructure.handler;

public class DailyLimitExceededException extends RuntimeException {
    public DailyLimitExceededException(String message) {
        super(message);
    }
}