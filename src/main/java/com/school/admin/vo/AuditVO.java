package com.school.admin.vo;

import lombok.Data;

@Data
public class AuditVO {
    private Long id;
    private Integer status;
    private String reason;
}
