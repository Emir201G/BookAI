package com.app.bookai.staff.domain.exception;

public class EmptyDayOffListException extends RuntimeException {
    public EmptyDayOffListException( ) {
        super("The day off list cannot be empty");

    }
}
