package com.example.LibraryApi.exceptions;

public class DuplicatedRecordException extends RuntimeException {

    public DuplicatedRecordException(String message) {
        super(message);
    }
}
