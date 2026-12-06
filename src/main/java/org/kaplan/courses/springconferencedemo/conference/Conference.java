package org.kaplan.courses.springconferencedemo.conference;

import org.springframework.data.annotation.Id;
import java.time.Instant;
import java.time.LocalDate;

public record Conference(
        @Id Long id,
        String name,
        String city,
        String venue,
        String timeZone,
        LocalDate startsOn,
        LocalDate endsOn,
        Instant cfpOpensAt,
        Instant cfpClosesAt) {
}
