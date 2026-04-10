package com.neutech.his.entity;

import lombok.Data;

@Data
public class AuditLog {
    
    private Long id;
    private String module;
    private String operation;
    private String targetId;
    private String content;
    private String operator;
    private String ip;
    private String createTime;
}
