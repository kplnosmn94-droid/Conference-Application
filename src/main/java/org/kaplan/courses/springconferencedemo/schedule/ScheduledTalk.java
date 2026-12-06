package org.kaplan.courses.springconferencedemo.schedule;

import org.kaplan.courses.springconferencedemo.speaker.Speaker;
import org.kaplan.courses.springconferencedemo.submission.Submission;

/**
 * A session together with its talk and its speaker.
 */
public record ScheduledTalk(Session session, Submission submission, Speaker speaker) {
}
