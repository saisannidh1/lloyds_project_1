package com.lloyds.demo.mapper;

import com.lloyds.demo.dto.*;
import com.lloyds.demo.entity.*;

import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class UserMapper {
    public User toUserEntity(UserRequestDTO dto) {
        User user = new User();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        return user;
    }

    public UserResponseDTO toUserResponse(User user) {
        return new UserResponseDTO(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getClasses()
                        .stream()
                        .map(this::toClassResponse)
                        .collect(Collectors.toList())
        );
    }


    public ClassEntity toClassEntity(ClassRequestDTO dto, User user) {
        ClassEntity cls = new ClassEntity();
        cls.setClassName(dto.getClassName());
        cls.setUser(user);
        return cls;
    }

    public ClassResponseDTO toClassResponse(ClassEntity cls) {
        return new ClassResponseDTO(
                cls.getId(),
                cls.getClassName(),
                cls.getAttendanceList()
                        .stream()
                        .map(this::toAttendanceResponse)
                        .collect(Collectors.toList())
        );
    }


    public Attendance toAttendanceEntity(
            AttendanceRequestDTO dto,
            ClassEntity cls) {

        Attendance attendance = new Attendance();
        attendance.setDate(dto.getDate());
        attendance.setPresent(dto.isPresent());
        attendance.setClassEntity(cls);
        return attendance;
    }

    public AttendanceResponseDTO toAttendanceResponse(Attendance attendance) {
        return new AttendanceResponseDTO(
                attendance.getDate(),
                attendance.isPresent()
        );
    }
}
