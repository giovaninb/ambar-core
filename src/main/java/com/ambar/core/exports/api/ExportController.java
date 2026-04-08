package com.ambar.core.exports.api;

import com.ambar.core.exports.application.CreateExportUseCase;
import com.ambar.core.exports.application.GetExportUseCase;
import jakarta.validation.Valid;
import java.net.URI;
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
@RequestMapping(value = "/api/exports", produces = MediaType.APPLICATION_JSON_VALUE)
public class ExportController {

    private final CreateExportUseCase createExport;
    private final GetExportUseCase getExport;

    public ExportController(CreateExportUseCase createExport, GetExportUseCase getExport) {
        this.createExport = createExport;
        this.getExport = getExport;
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ExportJobResponse> create(
            @Valid @RequestBody CreateExportRequest body, @AuthenticationPrincipal Jwt jwt) {
        var job = createExport.execute(jwt.getSubject(), body.getResourceType(), body.getResourceId(), body.getFormat());
        var response = ExportJobResponse.from(job);
        return ResponseEntity.created(URI.create("/api/exports/" + response.id())).body(response);
    }

    @GetMapping("/{exportId}")
    public ExportJobResponse get(@PathVariable UUID exportId, @AuthenticationPrincipal Jwt jwt) {
        return ExportJobResponse.from(getExport.execute(exportId, jwt.getSubject()));
    }
}
