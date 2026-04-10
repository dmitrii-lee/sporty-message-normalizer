package com.dmitrylee.messagenormalizer.queue;

import com.dmitrylee.messagenormalizer.model.NormalizedMessage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class LoggingMessageQueue implements MessageQueue {

    @Override
    public void send(NormalizedMessage message) {
        log.info("Message sent to queue: {}", message);
    }
}
