package org.kaplan.courses.springconferencedemo.submission;

import org.kaplan.courses.springconferencedemo.conference.Cfp;
import org.kaplan.courses.springconferencedemo.conference.CfpBadge;
import org.kaplan.courses.springconferencedemo.conference.Conference;
import org.kaplan.courses.springconferencedemo.speaker.Speaker;
import org.jspecify.annotations.Nullable;

import java.util.List;

/**
 * Everything the "Submit a talk" page shows.
 */
public record CfpPage(
        Conference conference,
        CfpBadge badge,
        Speaker me,
        TalkForm form,
        List<Problem> problems,
        List<FormatOption> formats,
        long mySubmissions,
        int maxSubmissions,
        String closedAt,
        String replyBy) {

    public @Nullable Problem problem(String field) {
        return problems.stream().filter(p -> field.equals(p.field())).findFirst().orElse(null);
    }

    public boolean open() {
        return badge.cfp() == Cfp.OPEN;
    }

    public record FormatOption(Format format, String blurb) {
    }

}
