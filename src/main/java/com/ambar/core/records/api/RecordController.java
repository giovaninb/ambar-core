package com.ambar.core.records.api;

import com.ambar.core.records.application.CreateRecordUseCase;
import com.ambar.core.records.application.ListRecordsByPatientUseCase;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import java.util.UUID;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/api/patients/{patientId}/records", produces = MediaType.APPLICATION_JSON_VALUE)
public class RecordController {

    private final CreateRecordUseCase createRecord;
    private final ListRecordsByPatientUseCase listRecords;

    public RecordController(CreateRecordUseCase createRecord, ListRecordsByPatientUseCase listRecords) {
        this.createRecord = createRecord;
        this.listRecords = listRecords;
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<RecordResponse> create(
            @PathVariable UUID patientId, @Valid @RequestBody CreateRecordRequest body, @AuthenticationPrincipal Jwt jwt) {
        var record =
                createRecord.execute(
                        jwt.getSubject(),
                        patientId,
                        body.getRecordedAt(),
                        body.getType(),
                        body.getTitle(),
                        body.getContent());
        RecordResponse response = RecordResponse.from(record);
        return ResponseEntity.created(URI.create("/api/patients/" + patientId + "/records/" + response.id()))
                .body(response);
    }

    @GetMapping
    public List<RecordResponse> list(@PathVariable UUID patientId, @AuthenticationPrincipal Jwt jwt) {
        return listRecords.execute(jwt.getSubject(), patientId).stream().map(RecordResponse::from).toList();
    }
}
