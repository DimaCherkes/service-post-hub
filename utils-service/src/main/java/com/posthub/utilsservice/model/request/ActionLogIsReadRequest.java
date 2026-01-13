package com.posthub.utilsservice.model.request;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class ActionLogIsReadRequest {
    private Integer userId;
    private List<Integer> ids;
}
