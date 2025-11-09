package com.fptu.hk7.msblindbox_se182750.shared.exception;

public class PasswordNotMatchException extends RuntimeException {
    public PasswordNotMatchException(String message) {
        super("Passwords and confirmation do not match!");
    }
}
