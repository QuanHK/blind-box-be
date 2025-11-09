package com.fptu.hk7.msblindbox_se182750.shared.exception;

public class AccountAlreadyExistException extends RuntimeException {
    public AccountAlreadyExistException(String message) {
        super("Account already exists!");
    }
}
