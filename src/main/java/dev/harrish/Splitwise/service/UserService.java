package dev.harrish.Splitwise.service;

import dev.harrish.Splitwise.entity.User;

public interface UserService
{
    User signup(String name, String email, String password);
    User login(String email, String password);
}
