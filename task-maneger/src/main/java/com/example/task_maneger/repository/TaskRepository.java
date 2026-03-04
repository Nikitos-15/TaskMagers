package com.example.task_maneger.repository;

import com.example.task_maneger.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    // Здесь можно добавлять свои методы, например:
    // List<Task> findByCompleted(boolean completed);
}