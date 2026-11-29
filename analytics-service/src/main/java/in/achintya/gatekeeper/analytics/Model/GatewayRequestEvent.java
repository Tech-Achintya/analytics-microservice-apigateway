package in.achintya.gatekeeper.analytics.Model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Document("gateway_requests")
public record GatewayRequestEvent(
        @Id String eventId,
        String correlationId,
        Long organizationId,
        String routeId,
        String method,
        int status,
        String outcome,
        long durationMs,
        Instant occurredAt
) {}