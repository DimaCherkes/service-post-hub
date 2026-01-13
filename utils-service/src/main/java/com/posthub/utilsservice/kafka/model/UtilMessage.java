package com.posthub.utilsservice.kafka.model;

import com.posthub.utilsservice.model.enums.ActionType;
import com.posthub.utilsservice.model.enums.PostHubService;
import com.posthub.utilsservice.model.enums.PriorityType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UtilMessage {
    private Integer userId;
    private ActionType actionType;
    private PriorityType priorityType;
    private PostHubService service;
    private String message;
}
