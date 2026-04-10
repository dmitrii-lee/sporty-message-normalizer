package com.dmitrylee.messagenormalizer.provider.beta;

import com.fasterxml.jackson.annotation.JsonProperty;

public record BetaOdds(
        @JsonProperty("event_id") String eventId,
        BetaOddsValues odds
) implements BetaMessage {
}
