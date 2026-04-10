package com.dmitrylee.messagenormalizer.provider.alpha;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, property = "msg_type")
@JsonSubTypes({
        @JsonSubTypes.Type(value = AlphaOddsUpdate.class, name = "odds_update"),
        @JsonSubTypes.Type(value = AlphaSettlement.class, name = "settlement")
})
public sealed interface AlphaMessage permits AlphaOddsUpdate, AlphaSettlement {
}
