package com.dmitrylee.messagenormalizer.provider.alpha;

import com.dmitrylee.messagenormalizer.model.MessageType;
import com.dmitrylee.messagenormalizer.model.NormalizedBetSettlement;
import com.dmitrylee.messagenormalizer.model.NormalizedOddsChange;
import com.dmitrylee.messagenormalizer.model.Outcome;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class AlphaNormalizerTest {

    private final AlphaNormalizer normalizer = new AlphaNormalizer();

    @Test
    void normalizesOddsUpdate() {
        var message = new AlphaOddsUpdate("ev123", Map.of(
                "1", new BigDecimal("2.0"),
                "X", new BigDecimal("3.1"),
                "2", new BigDecimal("3.8")
        ));

        var result = (NormalizedOddsChange) normalizer.normalize(message);

        assertThat(result.eventId()).isEqualTo("ev123");
        assertThat(result.messageType()).isEqualTo(MessageType.ODDS_CHANGE);
        assertThat(result.odds()).containsEntry(Outcome.HOME, new BigDecimal("2.0"));
        assertThat(result.odds()).containsEntry(Outcome.DRAW, new BigDecimal("3.1"));
        assertThat(result.odds()).containsEntry(Outcome.AWAY, new BigDecimal("3.8"));
    }

    @Test
    void normalizesSettlement() {
        var message = new AlphaSettlement("ev123", "1");

        var result = (NormalizedBetSettlement) normalizer.normalize(message);

        assertThat(result.eventId()).isEqualTo("ev123");
        assertThat(result.messageType()).isEqualTo(MessageType.BET_SETTLEMENT);
        assertThat(result.outcome()).isEqualTo(Outcome.HOME);
    }

    @Test
    void normalizesSettlementDraw() {
        var result = (NormalizedBetSettlement) normalizer.normalize(new AlphaSettlement("ev1", "X"));
        assertThat(result.outcome()).isEqualTo(Outcome.DRAW);
    }

    @Test
    void normalizesSettlementAway() {
        var result = (NormalizedBetSettlement) normalizer.normalize(new AlphaSettlement("ev1", "2"));
        assertThat(result.outcome()).isEqualTo(Outcome.AWAY);
    }

    @Test
    void throwsOnUnknownOutcome() {
        var message = new AlphaSettlement("ev123", "Z");
        assertThatThrownBy(() -> normalizer.normalize(message))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
