package com.codecompliance.tickets;

import java.time.LocalDateTime;

public record CodeComplianceTicketResponse(
        long ticketId,
        Long sourceQueueId,
        String sourceServiceRequestNumber,
        String description,
        String address,
        Double latitude,
        Double longitude,
        String violationCategory,
        String priority,
        Double routingConfidence,
        String intakeStatus,
        String statusReason,
        String inspectorNotes,
        String externalReference,
        String createdBy,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
