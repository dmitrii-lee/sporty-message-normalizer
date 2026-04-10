package com.dmitrylee.messagenormalizer.controller;

import com.dmitrylee.messagenormalizer.model.NormalizedMessage;
import com.dmitrylee.messagenormalizer.provider.beta.BetaMessage;
import com.dmitrylee.messagenormalizer.provider.beta.BetaNormalizer;
import com.dmitrylee.messagenormalizer.service.MessageProcessingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/provider-beta")
@RequiredArgsConstructor
public class ProviderBetaController {

    private final BetaNormalizer normalizer;
    private final MessageProcessingService processingService;

    @PostMapping("/feed")
    public ResponseEntity<Void> receiveFeed(@RequestBody BetaMessage message) {
        NormalizedMessage normalized = normalizer.normalize(message);
        processingService.process(normalized);
        return ResponseEntity.ok().build();
    }
}
