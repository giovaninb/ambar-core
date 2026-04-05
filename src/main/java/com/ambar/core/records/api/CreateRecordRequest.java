package com.ambar.core.records.api;

import com.ambar.core.records.domain.RecordType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.Instant;

public class CreateRecordRequest {

    @NotNull
    private Instant recordedAt;

    @NotNull
    private RecordType type;

    @NotBlank
    private String title;

    private String content;

    public Instant getRecordedAt() { return recordedAt; }
    public void setRecordedAt(Instant recordedAt) { this.recordedAt = recordedAt; }
    public RecordType getType() { return type; }
    public void setType(RecordType type) { this.type = type; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
}
