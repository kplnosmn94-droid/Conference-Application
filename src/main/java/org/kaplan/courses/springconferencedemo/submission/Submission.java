package org.kaplan.courses.springconferencedemo.submission;

import org.springframework.data.annotation.Id;

import java.time.Instant;

public record Submission(
        @Id Long id,
        Long conferenceId,
        Long speakerId,
        String title,
        String description,
        Level level,
        Format format,
        Track track,
        Status status,
        Instant submittedAt) {
}

