package com.app.bookai.staff.domain.exception;

public class EmptyWorkingHourOverrideListException extends RuntimeException {
    public EmptyWorkingHourOverrideListException() {
        super("The working hour override list cannot be empty");

    }
}
