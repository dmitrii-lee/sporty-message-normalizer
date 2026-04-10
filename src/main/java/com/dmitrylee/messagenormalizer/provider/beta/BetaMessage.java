package com.dmitrylee.messagenormalizer.provider.beta;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, property = "type")
@JsonSubTypes({
        @JsonSubTypes.Type(value = BetaOdds.class, name = "ODDS"),
        @JsonSubTypes.Type(value = BetaSettlement.class, name = "SETTLEMENT")
})
public sealed interface BetaMessage permits BetaOdds, BetaSettlement {
}
