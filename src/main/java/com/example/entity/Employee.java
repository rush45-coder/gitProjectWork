package com.example.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Getter
@Setter
@NoArgsConstructor
@ToString
@Table(name = "employee")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "firstname", nullable = false, unique = true)
    private String firstName;

    @Column(name = "lastname", nullable = false, unique = true)
    private String lastname;

    @Column(name = "email", nullable = false, unique = true)
    private String email;

}
