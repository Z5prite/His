package com.neutech.his.entity;

import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class DoctorSchedule {
    private Long id;
    private Long doctorId;
    private LocalDate scheduleDate;
    private String timePeriod;
    private Integer maxPatients;
    private Integer currentPatients;
    private Integer status;
    private LocalDateTime createTime;
    
    private String doctorName;
    private String deptName;
}