package org.kaplan.courses.springconferencedemo.home;


import org.kaplan.courses.springconferencedemo.submission.Track;

/** One track on the home page, with how many sessions it has on the schedule. */
public record TrackSummary(Track track, long sessions) {
}
