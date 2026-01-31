package com.lloyds.demo.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class AttendanceRequestDTO {

    private LocalDate date;
    private boolean present;
}
