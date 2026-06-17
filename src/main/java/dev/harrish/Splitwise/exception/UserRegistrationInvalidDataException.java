package dev.harrish.Splitwise.exception;

public class UserRegistrationInvalidDataException extends RuntimeException
{
    public UserRegistrationInvalidDataException(String message)
    {
        super(message);
    }
}
