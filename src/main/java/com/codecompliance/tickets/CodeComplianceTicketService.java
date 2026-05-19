package com.codecompliance.tickets;

import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.Set;
import java.util.logging.Logger;

@Service
public class CodeComplianceTicketService {
    private static final Logger LOGGER = Logger.getLogger(CodeComplianceTicketService.class.getName());
    private static final Set<String> ALLOWED_STATUSES = Set.of(
            "Received",
            "NeedsReview",
            "ReadyForInspection",
            "Assigned",
            "Rejected",
            "Closed"
    );

    private final JdbcTemplate jdbcTemplate;

    public CodeComplianceTicketService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public CodeComplianceTicketResponse create(CodeComplianceTicketCreateRequest request) {
        validate(request);

        String sql = """
                INSERT INTO code_compliance_tickets (
                    source_queue_id,
                    source_service_request_number,
                    description,
                    address,
                    latitude,
                    longitude,
                    violation_category,
                    priority,
                    routing_confidence,
                    intake_status,
                    status_reason,
                    inspector_notes,
                    external_reference
                )
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                RETURNING
                    ticket_id,
                    source_queue_id,
                    source_service_request_number,
                    description,
                    address,
                    latitude,
                    longitude,
                    violation_category,
                    priority,
                    routing_confidence,
                    intake_status,
                    status_reason,
                    inspector_notes,
                    external_reference,
                    created_by,
                    created_at,
                    updated_at
                """;

        CodeComplianceTicketResponse response = jdbcTemplate.queryForObject(
                sql,
                (resultSet, rowNumber) -> toResponse(resultSet),
                request.sourceQueueId(),
                blankToNull(request.sourceServiceRequestNumber()),
                request.description().trim(),
                blankToNull(request.address()),
                request.latitude(),
                request.longitude(),
                blankToNull(request.violationCategory()),
                blankToNull(request.priority()),
                request.routingConfidence(),
                request.intakeStatus(),
                blankToNull(request.statusReason()),
                blankToNull(request.inspectorNotes()),
                blankToNull(request.externalReference())
        );

        if (response == null) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Ticket insert did not return a row.");
        }

        LOGGER.info(() -> "Created code compliance ticket. ticketId=" + response.ticketId()
                + ", intakeStatus=" + response.intakeStatus());
        return response;
    }

    private void validate(CodeComplianceTicketCreateRequest request) {
        if (request == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "request body is required");
        }
        if (request.description() == null || request.description().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "description is required");
        }
        if (request.intakeStatus() == null || request.intakeStatus().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "intakeStatus is required");
        }
        if (!ALLOWED_STATUSES.contains(request.intakeStatus())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "invalid intakeStatus: " + request.intakeStatus());
        }
    }

    private CodeComplianceTicketResponse toResponse(ResultSet resultSet) throws SQLException {
        return new CodeComplianceTicketResponse(
                resultSet.getLong("ticket_id"),
                nullableLong(resultSet, "source_queue_id"),
                resultSet.getString("source_service_request_number"),
                resultSet.getString("description"),
                resultSet.getString("address"),
                nullableDouble(resultSet, "latitude"),
                nullableDouble(resultSet, "longitude"),
                resultSet.getString("violation_category"),
                resultSet.getString("priority"),
                nullableDouble(resultSet, "routing_confidence"),
                resultSet.getString("intake_status"),
                resultSet.getString("status_reason"),
                resultSet.getString("inspector_notes"),
                resultSet.getString("external_reference"),
                resultSet.getString("created_by"),
                toLocalDateTime(resultSet.getTimestamp("created_at")),
                toLocalDateTime(resultSet.getTimestamp("updated_at"))
        );
    }

    private Long nullableLong(ResultSet resultSet, String columnName) throws SQLException {
        long value = resultSet.getLong(columnName);
        return resultSet.wasNull() ? null : value;
    }

    private Double nullableDouble(ResultSet resultSet, String columnName) throws SQLException {
        double value = resultSet.getDouble(columnName);
        return resultSet.wasNull() ? null : value;
    }

    private String blankToNull(String value) {
        return value == null || value.isBlank() ? null : value.trim();
    }

    private LocalDateTime toLocalDateTime(Timestamp timestamp) {
        return timestamp == null ? null : timestamp.toLocalDateTime();
    }
}
