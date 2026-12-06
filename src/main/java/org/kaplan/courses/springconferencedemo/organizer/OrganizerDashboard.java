package org.kaplan.courses.springconferencedemo.organizer;

import org.kaplan.courses.springconferencedemo.conference.CfpBadge;
import org.kaplan.courses.springconferencedemo.conference.Conference;
import org.kaplan.courses.springconferencedemo.speaker.Speaker;
import org.kaplan.courses.springconferencedemo.submission.Status;
import org.kaplan.courses.springconferencedemo.submission.Submission;

import java.util.List;

/**
 * What the organizer sees after logging in: how the call for papers is going, and the
 * talks that still need a decision.
 */
public record OrganizerDashboard(Conference conference, CfpBadge cfp, List<Count> counts, List<ToDecide> toDecide) {

    public record Count(Status status, String label, long count) {
    }

    /** A talk still in review, with who submitted it and when. */
    public record ToDecide(Submission submission, Speaker speaker, String submittedOn) {
    }

}
