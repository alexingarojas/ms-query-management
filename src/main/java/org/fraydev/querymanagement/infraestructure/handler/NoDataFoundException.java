package org.fraydev.querymanagement.infraestructure.handler;

public class NoDataFoundException extends RuntimeException {
    public NoDataFoundException(String message) {
        super(message);
    }
}
