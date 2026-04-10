package com.dmitrylee.messagenormalizer.queue;

import com.dmitrylee.messagenormalizer.model.NormalizedMessage;

public interface MessageQueue {
    void send(NormalizedMessage message);
}
