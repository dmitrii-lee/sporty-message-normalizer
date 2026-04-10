package com.dmitrylee.messagenormalizer.provider.beta;

import java.math.BigDecimal;

public record BetaOddsValues(
        BigDecimal home,
        BigDecimal draw,
        BigDecimal away
) {
}
