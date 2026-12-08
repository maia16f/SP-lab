package ro.info.uvt.eventplanner.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ro.info.uvt.eventplanner.model.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}