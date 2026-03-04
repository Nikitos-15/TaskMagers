package com.example.task_maneger.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity  // Говорит Spring, что этот класс будет таблицей в БД
@Table(name = "tasks")  // Имя таблицы (можно не указывать, если совпадает с именем класса)
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // Автоматическое увеличение id
    private Long id;

    @Column(nullable = false)  // Поле не может быть пустым в БД
    private String title;

    private String description;  // Может быть null

    private LocalDate dueDate;   // Дата выполнения

    private boolean completed;   // Статус: выполнено или нет

    // Конструктор по умолчанию (обязателен для JPA)
    public Task() {}

    // Конструктор для удобного создания задач
    public Task(String title, String description, LocalDate dueDate) {
        this.title = title;
        this.description = description;
        this.dueDate = dueDate;
        this.completed = false;
    }

    // Геттеры и сеттеры (можно сгенерировать автоматически: Alt+Insert -> Getter and Setter)
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }
}