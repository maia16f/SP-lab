package ro.info.uvt.eventplanner.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ro.info.uvt.eventplanner.model.Category;
import ro.info.uvt.eventplanner.model.Event;
import ro.info.uvt.eventplanner.model.TaskItem;
import ro.info.uvt.eventplanner.repository.CategoryRepository;
import ro.info.uvt.eventplanner.repository.EventRepository;
import ro.info.uvt.eventplanner.model.EventSummary;

import java.util.List;

@RestController
@RequestMapping("/api")
public class EventController {

    private final EventRepository eventRepository;
    private final CategoryRepository categoryRepository;

    public EventController(EventRepository eventRepository, CategoryRepository categoryRepository) {
        this.eventRepository = eventRepository;
        this.categoryRepository = categoryRepository;
    }

    // <view> - toate evenimentele
    @GetMapping("/events")
    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }

    // <view> - un singur eveniment cu tot arborele lui
    @GetMapping("/events/{id}")
    public ResponseEntity<Event> getEvent(@PathVariable Long id) {
        return eventRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // <add> - adaugă un eveniment nou
    @PostMapping("/events")
    public Event createEvent(@RequestBody Event event) {
        return eventRepository.save(event);
    }

    // <add> - adaugă o categorie într-un eveniment
    @PostMapping("/events/{eventId}/categories")
    public ResponseEntity<Event> addCategory(@PathVariable Long eventId, @RequestBody Category category) {
        return eventRepository.findById(eventId).map(event -> {
            event.getCategories().add(category);
            return ResponseEntity.ok(eventRepository.save(event));
        }).orElse(ResponseEntity.notFound().build());
    }

    // <add> - adaugă un task într-o categorie
    @PostMapping("/categories/{categoryId}/tasks")
    public ResponseEntity<Category> addTask(@PathVariable Long categoryId, @RequestBody TaskItem task) {
        return categoryRepository.findById(categoryId).map(category -> {
            category.getTasks().add(task);
            return ResponseEntity.ok(categoryRepository.save(category));
        }).orElse(ResponseEntity.notFound().build());
    }
    @GetMapping("/events/{id}/summary")
    public ResponseEntity<EventSummary> getEventSummary(@PathVariable Long id) {
        return eventRepository.findById(id).map(event -> {
            int totalCategories = event.getCategories().size();
            int totalTasks = 0;
            double totalCost = 0.0;
            int totalPrepTime = 0;

            for (Category category : event.getCategories()) {
                totalTasks += category.getTasks().size();
                for (TaskItem task : category.getTasks()) {
                    totalCost += task.getCost();
                    totalPrepTime += task.getPrepTimeMinutes();
                }
            }

            EventSummary summary = new EventSummary(
                    event.getName(),
                    totalCategories,
                    totalTasks,
                    totalCost,
                    totalPrepTime
            );
            return ResponseEntity.ok(summary);
        }).orElse(ResponseEntity.notFound().build());
    }
    @DeleteMapping("/events/{id}")
    public ResponseEntity<Void> deleteEvent(@PathVariable Long id) {
        if (!eventRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        eventRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/events/{eventId}/categories/{categoryId}")
    public ResponseEntity<Void> deleteCategory(@PathVariable Long eventId, @PathVariable Long categoryId) {
        return eventRepository.findById(eventId).map(event -> {
            event.getCategories().removeIf(cat -> cat.getId().equals(categoryId));
            eventRepository.save(event);
            return ResponseEntity.noContent().<Void>build();
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/categories/{categoryId}/tasks/{taskId}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long categoryId, @PathVariable Long taskId) {
        return categoryRepository.findById(categoryId).map(category -> {
            category.getTasks().removeIf(task -> task.getId().equals(taskId));
            categoryRepository.save(category);
            return ResponseEntity.noContent().<Void>build();
        }).orElse(ResponseEntity.notFound().build());
    }
}