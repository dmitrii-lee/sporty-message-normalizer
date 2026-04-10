package com.dmitrylee.messagenormalizer.provider;

import com.dmitrylee.messagenormalizer.model.NormalizedMessage;

public interface MessageNormalizer<T> {
    NormalizedMessage normalize(T message);
}
