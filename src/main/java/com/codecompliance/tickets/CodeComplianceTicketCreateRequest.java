package com.codecompliance.tickets;

public record CodeComplianceTicketCreateRequest(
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
        String externalReference
) {
}
