package com.ambar.core.timeline.api;

import com.ambar.core.timeline.application.GetPatientTimelineUseCase;
import java.util.List;
import java.util.UUID;
import org.springframework.http.MediaType;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/api/patients/{patientId}/timeline", produces = MediaType.APPLICATION_JSON_VALUE)
public class TimelineController {

    private final GetPatientTimelineUseCase getTimeline;

    public TimelineController(GetPatientTimelineUseCase getTimeline) {
        this.getTimeline = getTimeline;
    }

    @GetMapping
    public List<TimelineEventResponse> get(@PathVariable UUID patientId, @AuthenticationPrincipal Jwt jwt) {
        return getTimeline.execute(jwt.getSubject(), patientId).stream()
                .map(TimelineEventResponse::from)
                .toList();
    }
}
