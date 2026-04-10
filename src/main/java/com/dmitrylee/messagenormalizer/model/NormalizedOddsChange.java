package com.dmitrylee.messagenormalizer.model;

import java.math.BigDecimal;
import java.util.Map;

public record NormalizedOddsChange(
        String eventId,
        Map<Outcome, BigDecimal> odds
) implements NormalizedMessage {

    @Override
    public MessageType messageType() {
        return MessageType.ODDS_CHANGE;
    }
}
