package com.ambar.core.timeline.api;

import com.ambar.core.timeline.application.TimelineEvent;
import com.ambar.core.timeline.application.TimelineEventType;
import java.time.Instant;
import java.util.UUID;

public record TimelineEventResponse(
        UUID sourceId, TimelineEventType type, Instant occurredAt, String title, String subtitle) {

    public static TimelineEventResponse from(TimelineEvent event) {
        return new TimelineEventResponse(
                event.sourceId(), event.type(), event.occurredAt(), event.title(), event.subtitle());
    }
}
