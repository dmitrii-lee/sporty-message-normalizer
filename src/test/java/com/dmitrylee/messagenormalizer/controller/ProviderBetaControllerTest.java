package com.dmitrylee.messagenormalizer.controller;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.dmitrylee.messagenormalizer.provider.beta.BetaNormalizer;
import com.dmitrylee.messagenormalizer.service.MessageProcessingService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(ProviderBetaController.class)
class ProviderBetaControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private BetaNormalizer normalizer;

    @MockitoBean
    private MessageProcessingService processingService;

    @Test
    void processesOdds() throws Exception {
        String json = """
                {
                  "type": "ODDS",
                  "event_id": "ev456",
                  "odds": {"home": 1.95, "draw": 3.2, "away": 4.0}
                }
                """;

        mockMvc.perform(post("/provider-beta/feed")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk());

        verify(normalizer).normalize(any());
        verify(processingService).process(any());
    }

    @Test
    void processesSettlement() throws Exception {
        String json = """
                {
                  "type": "SETTLEMENT",
                  "event_id": "ev456",
                  "result": "away"
                }
                """;

        mockMvc.perform(post("/provider-beta/feed")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk());

        verify(normalizer).normalize(any());
        verify(processingService).process(any());
    }

    @Test
    void returnsBadRequestForInvalidJson() throws Exception {
        mockMvc.perform(post("/provider-beta/feed")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{invalid}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void returnsBadRequestForUnknownType() throws Exception {
        String json = """
                {
                  "type": "UNKNOWN",
                  "event_id": "ev456"
                }
                """;

        mockMvc.perform(post("/provider-beta/feed")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isBadRequest());
    }
}
