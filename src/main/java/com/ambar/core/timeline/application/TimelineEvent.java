package com.ambar.core.timeline.application;

import java.time.Instant;
import java.util.UUID;

public record TimelineEvent(
        UUID sourceId,
        TimelineEventType type,
        Instant occurredAt,
        String title,
        String subtitle) {}
