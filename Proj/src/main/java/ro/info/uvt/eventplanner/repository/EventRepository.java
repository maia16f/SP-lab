package ro.info.uvt.eventplanner.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ro.info.uvt.eventplanner.model.Event;

public interface EventRepository extends JpaRepository<Event, Long> {
}