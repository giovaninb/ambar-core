package com.ambar.core;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@AutoConfigureMockMvc
class AmbarCoreApplicationTests {

    @Autowired
    private org.springframework.test.web.servlet.MockMvc mockMvc;

    @Test
    void contextLoads() {
        // smoke
    }

    @Test
    void apiRootReturnsServiceName() throws Exception {
        mockMvc.perform(get("/api"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.service").value("ambar-core"))
                .andExpect(jsonPath("$.status").value("ok"));
    }

    @Test
    void rootRedirectsToApi() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isFound());
    }

    @Test
    void actuatorHealthIsUp() throws Exception {
        mockMvc.perform(get("/actuator/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("UP"));
    }

    @Test
    void openApiDocsAreAvailable() throws Exception {
        mockMvc.perform(get("/v3/api-docs")).andExpect(status().isOk());
    }

    @Test
    void patientsEndpointRequiresAuthentication() throws Exception {
        mockMvc.perform(get("/api/patients")).andExpect(status().isUnauthorized());
    }
}
