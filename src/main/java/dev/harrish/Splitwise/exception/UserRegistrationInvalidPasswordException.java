package dev.harrish.Splitwise.exception;

public class UserRegistrationInvalidPasswordException extends RuntimeException {
    public UserRegistrationInvalidPasswordException(String message) {
        super(message);
    }
}
