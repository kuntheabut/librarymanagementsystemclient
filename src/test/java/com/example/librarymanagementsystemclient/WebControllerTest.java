package com.example.librarymanagementsystemclient;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

@SpringBootTest
class WebControllerTest {

    @Autowired
    private WebApplicationContext webApplicationContext;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
    }

    @Test
    void profilePageShouldRender() throws Exception {
        mockMvc.perform(get("/profile.html"))
                .andExpect(status().isOk())
                .andExpect(view().name("profile"));
    }

    @Test
    void forgotPasswordPageShouldRender() throws Exception {
        mockMvc.perform(get("/forgot-password.html"))
                .andExpect(status().isOk())
                .andExpect(view().name("forgot-password"));
    }
}
