package dev.harrish.Splitwise.exception;

public class UserRegistrationInvalidEmailException extends RuntimeException {
    public UserRegistrationInvalidEmailException(String message) {
        super(message);
    }
}
