package dev.harrish.Splitwise.dto;

import dev.harrish.Splitwise.entity.User;
import lombok.Getter;
import lombok.Setter;
import java.util.Currency;

@Getter
@Setter
public class UserAmount
{
    private User user;
    private double amount;
}
