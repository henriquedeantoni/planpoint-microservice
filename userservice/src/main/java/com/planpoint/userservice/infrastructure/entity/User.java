package com.planpoint.userservice.infrastructure.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "users")
@Builder
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private int userId;
    @Column(unique = true, length = 50)
    private String username;
    private String password;
    @Column(unique = true, length = 11)
    private String cpf;
    @Column(unique = true, length = 50)
    private String email;
    @Column(length = 50)
    private String firstName;
    @Column(length = 100)
    private String lastName;
    @Column(length = 8)
    private String birthdate;
}
