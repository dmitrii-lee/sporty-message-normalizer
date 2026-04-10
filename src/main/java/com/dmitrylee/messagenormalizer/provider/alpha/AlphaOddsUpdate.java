package com.dmitrylee.messagenormalizer.provider.alpha;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.util.Map;

public record AlphaOddsUpdate(
        @JsonProperty("event_id") String eventId,
        Map<String, BigDecimal> values
) implements AlphaMessage {
}
