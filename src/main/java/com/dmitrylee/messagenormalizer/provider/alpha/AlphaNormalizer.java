package com.dmitrylee.messagenormalizer.provider.alpha;

import com.dmitrylee.messagenormalizer.model.NormalizedBetSettlement;
import com.dmitrylee.messagenormalizer.model.NormalizedMessage;
import com.dmitrylee.messagenormalizer.model.NormalizedOddsChange;
import com.dmitrylee.messagenormalizer.model.Outcome;
import com.dmitrylee.messagenormalizer.provider.MessageNormalizer;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Map;

@Component
public class AlphaNormalizer implements MessageNormalizer<AlphaMessage> {

    private static final Map<String, Outcome> OUTCOME_MAP = Map.of(
            "1", Outcome.HOME,
            "X", Outcome.DRAW,
            "2", Outcome.AWAY
    );

    @Override
    public NormalizedMessage normalize(AlphaMessage message) {
        return switch (message) {
            case AlphaOddsUpdate odds -> normalizeOdds(odds);
            case AlphaSettlement settlement -> normalizeSettlement(settlement);
        };
    }

    private NormalizedOddsChange normalizeOdds(AlphaOddsUpdate odds) {
        Map<Outcome, BigDecimal> normalizedOdds = Map.of(
                Outcome.HOME, odds.values().get("1"),
                Outcome.DRAW, odds.values().get("X"),
                Outcome.AWAY, odds.values().get("2")
        );
        return new NormalizedOddsChange(odds.eventId(), normalizedOdds);
    }

    private NormalizedBetSettlement normalizeSettlement(AlphaSettlement settlement) {
        Outcome outcome = OUTCOME_MAP.get(settlement.outcome());
        if (outcome == null) {
            throw new IllegalArgumentException("Unknown alpha outcome: " + settlement.outcome());
        }
        return new NormalizedBetSettlement(settlement.eventId(), outcome);
    }
}
