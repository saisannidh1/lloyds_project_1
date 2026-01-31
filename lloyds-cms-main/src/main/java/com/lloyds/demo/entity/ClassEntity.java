package com.lloyds.demo.entity;

import jakarta.persistence.*;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Entity
@Table(name = "classes")
public class ClassEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String className;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @OneToMany(
            mappedBy = "classEntity",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<Attendance> attendanceList = new ArrayList<>();

    public ClassEntity() {}

    public ClassEntity(String className, User user) {
        this.className = className;
        this.user = user;
    }

    public void setClassName(String className) { this.className = className; }

    public void setUser(User user) { this.user = user; }

    public void setAttendanceList(List<Attendance> attendanceList) {
        this.attendanceList = attendanceList;
    }
}
