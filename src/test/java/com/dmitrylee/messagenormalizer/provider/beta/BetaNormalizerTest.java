package com.dmitrylee.messagenormalizer.provider.beta;

import com.dmitrylee.messagenormalizer.model.MessageType;
import com.dmitrylee.messagenormalizer.model.NormalizedBetSettlement;
import com.dmitrylee.messagenormalizer.model.NormalizedOddsChange;
import com.dmitrylee.messagenormalizer.model.Outcome;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class BetaNormalizerTest {

    private final BetaNormalizer normalizer = new BetaNormalizer();

    @Test
    void normalizesOdds() {
        var odds = new BetaOddsValues(
                new BigDecimal("1.95"),
                new BigDecimal("3.2"),
                new BigDecimal("4.0")
        );
        var message = new BetaOdds("ev456", odds);

        var result = (NormalizedOddsChange) normalizer.normalize(message);

        assertThat(result.eventId()).isEqualTo("ev456");
        assertThat(result.messageType()).isEqualTo(MessageType.ODDS_CHANGE);
        assertThat(result.odds()).containsEntry(Outcome.HOME, new BigDecimal("1.95"));
        assertThat(result.odds()).containsEntry(Outcome.DRAW, new BigDecimal("3.2"));
        assertThat(result.odds()).containsEntry(Outcome.AWAY, new BigDecimal("4.0"));
    }

    @Test
    void normalizesSettlementHome() {
        var result = (NormalizedBetSettlement) normalizer.normalize(new BetaSettlement("ev1", "home"));
        assertThat(result.eventId()).isEqualTo("ev1");
        assertThat(result.messageType()).isEqualTo(MessageType.BET_SETTLEMENT);
        assertThat(result.outcome()).isEqualTo(Outcome.HOME);
    }

    @Test
    void normalizesSettlementDraw() {
        var result = (NormalizedBetSettlement) normalizer.normalize(new BetaSettlement("ev1", "draw"));
        assertThat(result.outcome()).isEqualTo(Outcome.DRAW);
    }

    @Test
    void normalizesSettlementAway() {
        var result = (NormalizedBetSettlement) normalizer.normalize(new BetaSettlement("ev1", "away"));
        assertThat(result.outcome()).isEqualTo(Outcome.AWAY);
    }

    @Test
    void throwsOnUnknownResult() {
        var message = new BetaSettlement("ev1", "unknown");
        assertThatThrownBy(() -> normalizer.normalize(message))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
