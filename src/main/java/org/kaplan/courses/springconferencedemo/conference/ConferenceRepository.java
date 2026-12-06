package org.kaplan.courses.springconferencedemo.conference;

import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface ConferenceRepository extends CrudRepository<Conference, Long> {
    Optional<Conference> findFirstByOrderByStartsOnDesc();
}
