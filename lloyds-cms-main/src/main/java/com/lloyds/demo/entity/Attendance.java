package com.lloyds.demo.entity;

import jakarta.persistence.*;
import lombok.Getter;

import java.time.LocalDate;

@Getter
@Entity
@Table(name = "attendance")
public class Attendance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate date;
    private boolean present;

    @ManyToOne
    @JoinColumn(name = "class_id", nullable = false)
    private ClassEntity classEntity;

    public Attendance() {}

    public Attendance(LocalDate date, boolean present, ClassEntity classEntity) {
        this.date = date;
        this.present = present;
        this.classEntity = classEntity;
    }

    public void setDate(LocalDate date) { this.date = date; }

    public void setPresent(boolean present) { this.present = present; }

    public void setClassEntity(ClassEntity classEntity) {
        this.classEntity = classEntity;
    }
}
