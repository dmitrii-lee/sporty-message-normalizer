package com.dmitrylee.messagenormalizer.model;

public record NormalizedBetSettlement(
        String eventId,
        Outcome outcome
) implements NormalizedMessage {

    @Override
    public MessageType messageType() {
        return MessageType.BET_SETTLEMENT;
    }
}
