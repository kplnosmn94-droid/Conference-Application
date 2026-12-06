package org.kaplan.courses.springconferencedemo.api;

import java.util.List;

public record Schedule(String conference, List<Session> sessions) {
}
