package com.lloyds.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDate;

@Getter
@AllArgsConstructor
public class AttendanceResponseDTO {

    private LocalDate date;
    private boolean present;
}
