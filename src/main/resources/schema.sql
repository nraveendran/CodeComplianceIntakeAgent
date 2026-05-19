CREATE TABLE IF NOT EXISTS code_compliance_tickets (
    ticket_id BIGSERIAL PRIMARY KEY,
    source_queue_id BIGINT,
    source_service_request_number TEXT,
    description TEXT NOT NULL,
    address TEXT,
    latitude DOUBLE PRECISION,
    longitude DOUBLE PRECISION,
    violation_category TEXT,
    priority TEXT,
    routing_confidence DOUBLE PRECISION,
    intake_status TEXT NOT NULL CHECK (
        intake_status IN (
            'Received',
            'NeedsReview',
            'ReadyForInspection',
            'Assigned',
            'Rejected',
            'Closed'
        )
    ),
    status_reason TEXT,
    inspector_notes TEXT,
    external_reference TEXT,
    created_by TEXT DEFAULT 'CODE_COMPLIANCE_INTAKE_AGENT',
    created_at TIMESTAMP NOT NULL DEFAULT now(),
    updated_at TIMESTAMP NOT NULL DEFAULT now()
);

CREATE INDEX IF NOT EXISTS idx_code_compliance_tickets_status
ON code_compliance_tickets(intake_status);

CREATE INDEX IF NOT EXISTS idx_code_compliance_tickets_priority
ON code_compliance_tickets(priority);
