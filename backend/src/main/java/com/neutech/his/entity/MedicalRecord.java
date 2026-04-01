package com.neutech.his.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class MedicalRecord {
    private Long id;
    private String recordNo;
    private Long regId;
    private Long patientId;
    private Long doctorId;
    private Long deptId;
    private String chiefComplaint;
    private String presentIllness;
    private String pastHistory;
    private String physicalExam;
    private String diagnosis;
    private String advice;
    private Integer status;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    
    private String patientName;
    private String doctorName;
}