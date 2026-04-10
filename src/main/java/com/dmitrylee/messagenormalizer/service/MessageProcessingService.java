package com.dmitrylee.messagenormalizer.service;

import com.dmitrylee.messagenormalizer.model.NormalizedMessage;
import com.dmitrylee.messagenormalizer.queue.MessageQueue;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MessageProcessingService {

    private final MessageQueue messageQueue;

    public void process(NormalizedMessage message) {
        messageQueue.send(message);
    }
}
