package com.neutech.his.entity;

import lombok.Data;

@Data
public class SystemParam {
    
    private Long id;
    private String paramKey;
    private String paramValue;
    private String description;
    private Integer status;
    private String createTime;
    private String updateTime;
}
