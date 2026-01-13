package com.posthub.utilsservice.service;

import com.posthub.utilsservice.entity.ActionLog;
import com.posthub.utilsservice.kafka.model.UtilMessage;
import com.posthub.utilsservice.model.dto.ActionLogDTO;
import com.posthub.utilsservice.model.request.ActionLogIsReadRequest;
import com.posthub.utilsservice.model.response.ActionLogIsReadResponse;
import com.posthub.utilsservice.model.response.PaginationResponse;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.domain.Pageable;

public interface ActionLogService {

    ActionLogDTO getActionLog(Integer logId, Integer userId);

    PaginationResponse<ActionLogDTO> findAll(Pageable pageable);

    ActionLogIsReadResponse setIsReadEqualsTrue(@NotNull ActionLogIsReadRequest request);

    ActionLog saveLogFromKafkaMessage(UtilMessage message);

}
