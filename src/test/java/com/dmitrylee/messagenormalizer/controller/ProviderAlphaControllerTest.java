package com.dmitrylee.messagenormalizer.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.dmitrylee.messagenormalizer.provider.alpha.AlphaNormalizer;
import com.dmitrylee.messagenormalizer.service.MessageProcessingService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(ProviderAlphaController.class)
class ProviderAlphaControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private AlphaNormalizer normalizer;

    @MockitoBean
    private MessageProcessingService processingService;

    @Test
    void processesOddsUpdate() throws Exception {
        String json = """
                {
                  "msg_type": "odds_update",
                  "event_id": "ev123",
                  "values": {"1": 2.0, "X": 3.1, "2": 3.8}
                }
                """;

        mockMvc.perform(post("/provider-alpha/feed")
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
                  "msg_type": "settlement",
                  "event_id": "ev123",
                  "outcome": "1"
                }
                """;

        mockMvc.perform(post("/provider-alpha/feed")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk());

        verify(normalizer).normalize(any());
        verify(processingService).process(any());
    }

    @Test
    void returnsBadRequestForInvalidJson() throws Exception {
        mockMvc.perform(post("/provider-alpha/feed")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{invalid}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void returnsBadRequestForUnknownMessageType() throws Exception {
        String json = """
                {
                  "msg_type": "unknown",
                  "event_id": "ev123"
                }
                """;

        mockMvc.perform(post("/provider-alpha/feed")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isBadRequest());
    }
}
