package dev.harrish.Splitwise.service;

import dev.harrish.Splitwise.entity.User;
import dev.harrish.Splitwise.exception.InvalidUserPasswordException;
import dev.harrish.Splitwise.exception.UserEmailNotFoundException;
import dev.harrish.Splitwise.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserServiceImpl implements UserService
{
    @Autowired
    private UserRepository userRepository;

    @Transactional(isolation = Isolation.SERIALIZABLE)
    @Override
    public User signup(String name, String email, String password)
    {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setPassword(encoder.encode(password));
        return userRepository.save(user);
    }

    @Override
    public User login(String email, String password)
    {
        User savedUser = userRepository.findByEmail(email);
        if(savedUser == null)
        {
            throw new UserEmailNotFoundException("User with this email id does not exist");
        }
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        if(encoder.matches(password, savedUser.getPassword()))
        {
            return savedUser;
        }
        throw new InvalidUserPasswordException("Invalid password");
    }
}
