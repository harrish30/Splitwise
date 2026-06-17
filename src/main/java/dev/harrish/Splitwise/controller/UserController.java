package dev.harrish.Splitwise.controller;

import dev.harrish.Splitwise.dto.UserLoginRequestDTO;
import dev.harrish.Splitwise.dto.UserRegistrationRequestDTO;
import dev.harrish.Splitwise.entity.User;
import dev.harrish.Splitwise.exception.InvalidCredentialsException;
import dev.harrish.Splitwise.exception.UserRegistrationInvalidDataException;
import dev.harrish.Splitwise.exception.UserRegistrationInvalidEmailException;
import dev.harrish.Splitwise.exception.UserRegistrationInvalidPasswordException;
import dev.harrish.Splitwise.mapper.EntityDTOMapper;
import dev.harrish.Splitwise.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController
{
    @Autowired
    private UserService userService;

    @PostMapping("/signup")
    public ResponseEntity signUp(@RequestBody UserRegistrationRequestDTO userRegistrationRequestDTO)
    {
        validateUserRegistrationRequestDTO(userRegistrationRequestDTO);
        User savedUser = userService.signup(userRegistrationRequestDTO.getName(), userRegistrationRequestDTO.getEmail(), userRegistrationRequestDTO.getPassword());
        return ResponseEntity.ok(EntityDTOMapper.toUserDTO(savedUser));
    }

    @PostMapping("/login")
    public ResponseEntity login(@RequestBody UserLoginRequestDTO userLoginRequestDTO)
    {
        //todo : validation -> done
        if(userLoginRequestDTO.getEmail() == null && userLoginRequestDTO.getEmail().isBlank() ||
                userLoginRequestDTO.getPassword() == null && userLoginRequestDTO.getPassword().isBlank())
        {
            throw new InvalidCredentialsException("Login email or password is invalid");
        }
        User savedUser = userService.login(userLoginRequestDTO.getEmail(), userLoginRequestDTO.getPassword());
        return ResponseEntity.ok(EntityDTOMapper.toUserDTO(savedUser));
    }

    private void validateUserRegistrationRequestDTO(UserRegistrationRequestDTO userRegistrationRequestDTO)
    {
        //do both using regex -> done
        //todo: validate if the email is proper
        //todo: validate if password has at least 8 characters including a small, capital, numeric and special character
        if(userRegistrationRequestDTO.getName() == null && userRegistrationRequestDTO.getName().isBlank() ||
        userRegistrationRequestDTO.getEmail() == null && userRegistrationRequestDTO.getEmail().isBlank() ||
        userRegistrationRequestDTO.getPassword() == null && userRegistrationRequestDTO.getPassword().isBlank())
        {
            throw new UserRegistrationInvalidDataException("Invalid Signup data");
        }

        if(!checkEmail(userRegistrationRequestDTO.getEmail()))
        {
            throw new UserRegistrationInvalidEmailException("Invalid email");
        }

        if(!checkPassword(userRegistrationRequestDTO.getPassword()))
        {
            throw new UserRegistrationInvalidPasswordException("Invalid password");
        }
    }

    private boolean checkEmail(String email)
    {
        String regex = "^[A-Za-z0-9+%._-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$";
        return email.matches(regex);
    }
    private boolean checkPassword(String password)
    {
        String regex = "^(?=.*[a-z])(?=.*[A-Z])(?=.*[0-9])(?=.*[!@#$%^&*]).{8,}$";
        return password.matches(regex);
    }
}
