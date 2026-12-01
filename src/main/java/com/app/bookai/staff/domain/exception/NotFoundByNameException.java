package com.app.bookai.staff.domain.exception;

public class NotFoundByNameException extends RuntimeException {
    public NotFoundByNameException(String name) {
        super("Not found by name " + name);
    }
}
