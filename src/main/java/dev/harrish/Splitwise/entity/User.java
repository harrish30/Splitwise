package dev.harrish.Splitwise.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity(name = "SPLITWISE_USER")
@Getter
@Setter
public class User extends BaseModel
{
    private String name;
    private String email;
    private String password;
    @ManyToMany
    private List <User> friends = new ArrayList<>();
    @ManyToMany
    private List <Group> groups = new ArrayList<>();
}
