package com.dmitrylee.messagenormalizer.model;

public sealed interface NormalizedMessage permits NormalizedOddsChange, NormalizedBetSettlement {
    String eventId();
    MessageType messageType();
}
