package com.dmitrylee.messagenormalizer.provider.beta;

import com.fasterxml.jackson.annotation.JsonProperty;

public record BetaSettlement(
        @JsonProperty("event_id") String eventId,
        String result
) implements BetaMessage {
}
