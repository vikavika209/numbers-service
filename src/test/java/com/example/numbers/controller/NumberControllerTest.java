package com.example.numbers.controller;

import com.example.numbers.entity.NumberEntry;
import com.example.numbers.repo.NumberRepository;
import com.example.numbers.service.NumberService;
import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class NumberControllerTest {

    private MockMvc mockMvc;

    @Test
    void add_returnsOkAndList() throws Exception {
        NumberRepository repo = mock(NumberRepository.class);
        NumberService service = new NumberService(repo);
        when(repo.findAllValuesSortedAsc()).thenReturn(List.of(3L, 5L, 10L));

        mockMvc = MockMvcBuilders.standaloneSetup(new NumberController(service)).build();

        mockMvc.perform(post("/numbers/{value}", 3))
                .andExpect(status().isOk())
                .andExpect(content().json("[3,5,10]"));

        verify(repo).save(any(NumberEntry.class));
        verify(repo).findAllValuesSortedAsc();
    }
}