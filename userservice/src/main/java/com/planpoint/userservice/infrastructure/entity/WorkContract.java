package com.planpoint.userservice.infrastructure.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

import java.time.LocalTime;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class WorkContract {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long workId;
    private int hoursPerWeek;
    private boolean workOnWeekends;
    private LocalTime firstPeriodStart;
    private LocalTime firstPeriodEnd;
    private LocalTime secondPeriodStart;
    private LocalTime secondPeriodEnd;
    private LocalTime thirdPeriodStart;
    private LocalTime thirdPeriodEnd;
    private int minutesTolerance;
    private double grossSalaryPerMonth;
    private String filial;
}
