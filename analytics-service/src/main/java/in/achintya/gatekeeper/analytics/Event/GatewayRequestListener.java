package in.achintya.gatekeeper.analytics.Event;

import in.achintya.gatekeeper.analytics.Model.GatewayRequestEvent;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

@Component
public class GatewayRequestListener {

    private final ObjectMapper objectMapper;
    private final MongoTemplate mongoTemplate;

    public GatewayRequestListener(ObjectMapper objectMapper, MongoTemplate mongoTemplate) {
        this.objectMapper = objectMapper;
        this.mongoTemplate = mongoTemplate;
    }

    @KafkaListener(topics = "${analytics.kafka.request-topic}")
    public void receive(String json) {
        GatewayRequestEvent event = objectMapper.readValue(json, GatewayRequestEvent.class);

        if (event.eventId() == null || event.eventId().isBlank()) {
            throw new IllegalArgumentException("Gateway request event is missing eventId");
        }

        mongoTemplate.save(event);
    }
}