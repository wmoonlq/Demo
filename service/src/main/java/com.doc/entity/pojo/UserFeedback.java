package com.doc.entity.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

/**
 * 用户反馈实体类 - Lombok版本
 */
@Data
public class UserFeedback {
    private String id;
    private String userName;
    private String feedbackType;
    private String feedbackContent;
    private String contactInfo;
    private String status;
    private LocalDateTime createdAt;
}