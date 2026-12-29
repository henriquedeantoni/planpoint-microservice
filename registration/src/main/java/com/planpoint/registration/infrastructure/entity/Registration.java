package com.planpoint.registration.infrastructure.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name = "registration")
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Registration {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "registration_id")
    private Long registrationId;
    @Column(name = "registered_at", nullable = false)
    private LocalDateTime registeredAt;
    @Column(name = "email", length = 100)
    private String email;
    @Column(name = "is_auto")
    private boolean isAuto;
    @Column(name = "claim", length = 100)
    private String claim;
    @Column(name = "justification", length = 500)
    private String justification;
}
