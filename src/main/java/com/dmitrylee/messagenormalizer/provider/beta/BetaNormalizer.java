package com.dmitrylee.messagenormalizer.provider.beta;

import com.dmitrylee.messagenormalizer.model.NormalizedBetSettlement;
import com.dmitrylee.messagenormalizer.model.NormalizedMessage;
import com.dmitrylee.messagenormalizer.model.NormalizedOddsChange;
import com.dmitrylee.messagenormalizer.model.Outcome;
import com.dmitrylee.messagenormalizer.provider.MessageNormalizer;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Map;

@Component
public class BetaNormalizer implements MessageNormalizer<BetaMessage> {

    private static final Map<String, Outcome> OUTCOME_MAP = Map.of(
            "home", Outcome.HOME,
            "draw", Outcome.DRAW,
            "away", Outcome.AWAY
    );

    @Override
    public NormalizedMessage normalize(BetaMessage message) {
        return switch (message) {
            case BetaOdds odds -> normalizeOdds(odds);
            case BetaSettlement settlement -> normalizeSettlement(settlement);
        };
    }

    private NormalizedOddsChange normalizeOdds(BetaOdds odds) {
        Map<Outcome, BigDecimal> normalizedOdds = Map.of(
                Outcome.HOME, odds.odds().home(),
                Outcome.DRAW, odds.odds().draw(),
                Outcome.AWAY, odds.odds().away()
        );
        return new NormalizedOddsChange(odds.eventId(), normalizedOdds);
    }

    private NormalizedBetSettlement normalizeSettlement(BetaSettlement settlement) {
        Outcome outcome = OUTCOME_MAP.get(settlement.result());
        if (outcome == null) {
            throw new IllegalArgumentException("Unknown beta result: " + settlement.result());
        }
        return new NormalizedBetSettlement(settlement.eventId(), outcome);
    }
}
