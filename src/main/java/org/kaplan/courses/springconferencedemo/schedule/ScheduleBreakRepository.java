package org.kaplan.courses.springconferencedemo.schedule;

import org.springframework.data.repository.ListCrudRepository;

import java.util.List;

public interface ScheduleBreakRepository extends ListCrudRepository<ScheduleBreak, Long> {

    List<ScheduleBreak> findByConferenceIdOrderByStartsAt(Long conferenceId);

}
