package com.app.bookai.staff.domain.exception;

public class NameAlreadyExistsException extends RuntimeException {
    public NameAlreadyExistsException(String name) {
        super("Name " + name + " already exists");
    }
}
