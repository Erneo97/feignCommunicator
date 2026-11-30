package pl.erneo97.git_communicator.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import pl.erneo97.git_communicator.model.Repository;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class RepositoryControllerIntegrationTest {
    @Autowired
    MockMvc mockMvc;

    @Test
    void getRepository_RepositoryExists_returnsRepository() throws Exception {
        // given
        String owner = "Erneo97",
                searched = "feignCommunicator";

        // when + then
        mockMvc.perform(get(String.format("/repositories/%s/%s", owner, searched)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.fullName").value(String.format("%s", Repository.createFullName(owner, searched))))
                .andExpect(jsonPath("$.createdAt").value("2026-11-27T11:06:01"));
    }
}