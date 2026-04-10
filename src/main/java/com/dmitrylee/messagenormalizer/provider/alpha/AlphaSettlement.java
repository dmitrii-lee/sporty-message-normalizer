package com.dmitrylee.messagenormalizer.provider.alpha;

import com.fasterxml.jackson.annotation.JsonProperty;

public record AlphaSettlement(
        @JsonProperty("event_id") String eventId,
        String outcome
) implements AlphaMessage {
}
