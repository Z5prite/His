package com.neutech.his.entity;

import lombok.Data;

@Data
public class OperationLog {
    
    private Long id;
    private String type;
    private String content;
    private String operator;
    private String ip;
    private String createTime;
}
