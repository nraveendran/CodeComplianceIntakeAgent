package com.codecompliance.tickets;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

@Component
public class CodeComplianceTicketMcpTools {
    private final CodeComplianceTicketService ticketService;

    public CodeComplianceTicketMcpTools(CodeComplianceTicketService ticketService) {
        this.ticketService = ticketService;
    }

    @Tool(
            name = "create_code_compliance_ticket",
            description = "Create a code compliance ticket from an intake request."
    )
    public CodeComplianceTicketResponse createCodeComplianceTicket(
            @ToolParam(description = "Source queue row identifier.", required = false) Long sourceQueueId,
            @ToolParam(description = "Original service request number.", required = false) String sourceServiceRequestNumber,
            @ToolParam(description = "Description of the suspected code compliance issue.") String description,
            @ToolParam(description = "Street address or location description.", required = false) String address,
            @ToolParam(description = "Latitude of the reported issue.", required = false) Double latitude,
            @ToolParam(description = "Longitude of the reported issue.", required = false) Double longitude,
            @ToolParam(description = "Violation category inferred or supplied during intake.", required = false) String violationCategory,
            @ToolParam(description = "Priority for the ticket.", required = false) String priority,
            @ToolParam(description = "Routing confidence score from 0.0 to 1.0.", required = false) Double routingConfidence,
            @ToolParam(description = "Ticket intake status. Allowed values: Received, NeedsReview, ReadyForInspection, Assigned, Rejected, Closed.") String intakeStatus,
            @ToolParam(description = "Reason for the current status.", required = false) String statusReason,
            @ToolParam(description = "Notes for the inspector.", required = false) String inspectorNotes,
            @ToolParam(description = "External system reference identifier.", required = false) String externalReference
    ) {
        CodeComplianceTicketCreateRequest request = new CodeComplianceTicketCreateRequest(
                sourceQueueId,
                sourceServiceRequestNumber,
                description,
                address,
                latitude,
                longitude,
                violationCategory,
                priority,
                routingConfidence,
                intakeStatus,
                statusReason,
                inspectorNotes,
                externalReference
        );
        return ticketService.create(request);
    }
}
