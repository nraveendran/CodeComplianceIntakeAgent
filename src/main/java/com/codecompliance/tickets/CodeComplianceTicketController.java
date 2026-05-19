package com.codecompliance.tickets;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/code-compliance/tickets")
public class CodeComplianceTicketController {
    private final CodeComplianceTicketService ticketService;

    public CodeComplianceTicketController(CodeComplianceTicketService ticketService) {
        this.ticketService = ticketService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CodeComplianceTicketResponse create(@RequestBody CodeComplianceTicketCreateRequest request) {
        return ticketService.create(request);
    }
}
