package com.springboot.todo.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Set;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String userName;
    private String email;
    private String name;
    @ManyToMany
    @JoinTable(name ="user_roles",joinColumns=@JoinColumn(
            name = "user_id" ,referencedColumnName = "id"
    ),inverseJoinColumns = @JoinColumn(
            name = "role_id",referencedColumnName = "roleId"
    ))
    private Set<Role> roles;
}
