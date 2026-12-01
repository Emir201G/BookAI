package com.app.bookai.staff.domain.exception;

public class EmptyWorkingHourListException extends RuntimeException {
    public EmptyWorkingHourListException() {
        super("The working hour list cannot be empty");

    }
}
