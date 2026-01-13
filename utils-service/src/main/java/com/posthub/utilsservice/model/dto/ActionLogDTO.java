package com.posthub.utilsservice.model.dto;

import com.posthub.utilsservice.model.enums.ActionType;
import com.posthub.utilsservice.model.enums.PostHubService;
import com.posthub.utilsservice.model.enums.PriorityType;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ActionLogDTO {
    private Integer id;
    private Integer userId;

    private ActionType actionType;
    private PriorityType priorityType;
    private PostHubService service;

    private LocalDateTime createdAt;
    private String message;
    private Boolean isRead;
}
