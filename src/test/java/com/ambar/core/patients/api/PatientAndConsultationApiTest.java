package com.ambar.core.patients.api;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.jwt;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.time.Instant;
import java.util.Map;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

@SpringBootTest
@AutoConfigureMockMvc
class PatientAndConsultationApiTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void createPatientListAndCreateConsultation() throws Exception {
        mockMvc.perform(
                        post("/api/patients")
                                .with(jwt().jwt(j -> j.subject("user-1")))
                                .contentType(MediaType.APPLICATION_JSON)
                                .content("{\"displayName\":\"Ana\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.displayName").value("Ana"));

        mockMvc.perform(get("/api/patients").with(jwt().jwt(j -> j.subject("user-1"))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.items[0].displayName").value("Ana"))
                .andExpect(jsonPath("$.total").value(1));

        MvcResult listResult =
                mockMvc.perform(get("/api/patients").with(jwt().jwt(j -> j.subject("user-1")))).andReturn();
        String body = listResult.getResponse().getContentAsString();
        String idStr = objectMapper.readTree(body).get("items").get(0).get("id").asText();
        UUID patientId = UUID.fromString(idStr);

        Instant when = Instant.parse("2025-06-01T10:00:00Z");
        Map<String, Object> consultationJson =
                Map.of(
                        "patientId", patientId.toString(),
                        "occurredOn", when.toString(),
                        "status", "FINAL",
                        "reason", "Check-up");

        mockMvc.perform(
                        post("/api/consultations")
                                .with(jwt().jwt(j -> j.subject("user-1")))
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(consultationJson)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.reason").value("Check-up"))
                .andExpect(jsonPath("$.patientId").value(patientId.toString()));

        mockMvc.perform(
                        get("/api/patients/" + patientId + "/consultations")
                                .with(jwt().jwt(j -> j.subject("user-1"))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].reason").value("Check-up"));
    }

    @Test
    void getUnknownPatientReturns404() throws Exception {
        UUID random = UUID.randomUUID();
        mockMvc.perform(get("/api/patients/" + random).with(jwt().jwt(j -> j.subject("user-1"))))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.title").value("Patient not found"));
    }

    @Test
    void createConsultationForMissingPatientReturns404() throws Exception {
        UUID missing = UUID.randomUUID();
        Map<String, Object> consultationJson =
                Map.of(
                        "patientId", missing.toString(),
                        "occurredOn", "2025-01-01T12:00:00Z");
        mockMvc.perform(
                        post("/api/consultations")
                                .with(jwt().jwt(j -> j.subject("user-1")))
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(consultationJson)))
                .andExpect(status().isNotFound());
    }

    @Test
    void invalidPatientBodyReturns400() throws Exception {
        mockMvc.perform(
                        post("/api/patients")
                                .with(jwt().jwt(j -> j.subject("user-1")))
                                .contentType(MediaType.APPLICATION_JSON)
                                .content("{\"displayName\":\"\"}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void cannotReadPatientFromAnotherOwner() throws Exception {
        MvcResult result =
                mockMvc.perform(
                                post("/api/patients")
                                        .with(jwt().jwt(j -> j.subject("owner-a")))
                                        .contentType(MediaType.APPLICATION_JSON)
                                        .content("{\"displayName\":\"Paciente A\"}"))
                        .andExpect(status().isCreated())
                        .andReturn();

        UUID patientId = UUID.fromString(objectMapper.readTree(result.getResponse().getContentAsString()).get("id").asText());

        mockMvc.perform(get("/api/patients/" + patientId).with(jwt().jwt(j -> j.subject("owner-b"))))
                .andExpect(status().isNotFound());
    }

    @Test
    void timelineAggregatesConsultationsSymptomsAndRecords() throws Exception {
        MvcResult patientRes =
                mockMvc.perform(
                                post("/api/patients")
                                        .with(jwt().jwt(j -> j.subject("owner-x")))
                                        .contentType(MediaType.APPLICATION_JSON)
                                        .content("{\"displayName\":\"Paciente Timeline\"}"))
                        .andExpect(status().isCreated())
                        .andReturn();

        UUID patientId = UUID.fromString(objectMapper.readTree(patientRes.getResponse().getContentAsString()).get("id").asText());

        Map<String, Object> consultationJson =
                Map.of(
                        "patientId", patientId.toString(),
                        "occurredOn", "2025-06-01T10:00:00Z",
                        "status", "FINAL",
                        "reason", "Consulta inicial");
        mockMvc.perform(
                        post("/api/consultations")
                                .with(jwt().jwt(j -> j.subject("owner-x")))
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(consultationJson)))
                .andExpect(status().isCreated());

        mockMvc.perform(
                        post("/api/patients/" + patientId + "/symptoms")
                                .with(jwt().jwt(j -> j.subject("owner-x")))
                                .contentType(MediaType.APPLICATION_JSON)
                                .content("{\"observedAt\":\"2025-06-02T10:00:00Z\",\"name\":\"Headache\",\"severity\":4}"))
                .andExpect(status().isCreated());

        mockMvc.perform(
                        post("/api/patients/" + patientId + "/records")
                                .with(jwt().jwt(j -> j.subject("owner-x")))
                                .contentType(MediaType.APPLICATION_JSON)
                                .content("{\"recordedAt\":\"2025-06-03T10:00:00Z\",\"type\":\"NOTE\",\"title\":\"Clinical note\",\"content\":\"stable\"}"))
                .andExpect(status().isCreated());

        mockMvc.perform(get("/api/patients/" + patientId + "/timeline").with(jwt().jwt(j -> j.subject("owner-x"))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(3));
    }

    @Test
    void listPatientsSupportsQueryAndPagination() throws Exception {
        mockMvc.perform(
                        post("/api/patients")
                                .with(jwt().jwt(j -> j.subject("owner-q")))
                                .contentType(MediaType.APPLICATION_JSON)
                                .content("{\"displayName\":\"Ana Clara\"}"))
                .andExpect(status().isCreated());

        mockMvc.perform(
                        post("/api/patients")
                                .with(jwt().jwt(j -> j.subject("owner-q")))
                                .contentType(MediaType.APPLICATION_JSON)
                                .content("{\"displayName\":\"Bruno\"}"))
                .andExpect(status().isCreated());

        mockMvc.perform(
                        get("/api/patients?page=0&size=1&sort=displayName,asc&q=ana")
                                .with(jwt().jwt(j -> j.subject("owner-q"))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.items.length()").value(1))
                .andExpect(jsonPath("$.items[0].displayName").value("Ana Clara"))
                .andExpect(jsonPath("$.total").value(1))
                .andExpect(jsonPath("$.page").value(0))
                .andExpect(jsonPath("$.size").value(1));
    }

    @Test
    void dashboardSummaryReturnsBasicKpis() throws Exception {
        mockMvc.perform(
                        post("/api/patients")
                                .with(jwt().jwt(j -> j.subject("owner-kpi")))
                                .contentType(MediaType.APPLICATION_JSON)
                                .content("{\"displayName\":\"Paciente KPI\"}"))
                .andExpect(status().isCreated());

        mockMvc.perform(get("/api/dashboard/summary").with(jwt().jwt(j -> j.subject("owner-kpi"))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalPatients").value(1));
    }
}
