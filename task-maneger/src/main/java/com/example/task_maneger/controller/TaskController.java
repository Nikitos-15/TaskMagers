package com.example.task_maneger.controller;
import com.example.task_maneger.model.Task;
import com.example.task_maneger.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PathVariable;
import java.time.LocalDate;
import java.util.List;

@Controller
public class TaskController {

    @Autowired
    private TaskRepository taskRepository;

    @GetMapping("/")
    public String index(Model model){
        List<Task> tasks = taskRepository.findAll();
        model.addAttribute("tasks",tasks);
        return "index";
    }

    @GetMapping("/test-add")
    public String showAddFrom(){
        System.out.println("=== МЕТОД ВЫЗВАН ===");
        return"add-task";
    }

    @PostMapping("/tasks/add")
    public String addTask(
                          @RequestParam String title,
                          @RequestParam(required = false) String description,
                          @RequestParam(required = false) LocalDate dueDate)
                          {
    Task task = new Task(title,description,dueDate);
    taskRepository.save(task);
    return "redirect:/";
    }

    @GetMapping("/tasks/edit/{id}")
    public String showEditFrom(@PathVariable Long id,Model model){
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid task Id:" + id));
        model.addAttribute("task",task);
        return "edit-task";
    }

    @PostMapping("/tasks/update/{id}")
    public String updateTask(@PathVariable Long id,
                            @RequestParam String title,
                             @RequestParam(required = false)String description,
                             @RequestParam(required = false)LocalDate dueDate){
        Task task = taskRepository.findById(id).orElseThrow(()-> new IllegalArgumentException("Invalid task Id:" + id));
        task.setTitle(title);
        task.setDescription(description);
        task.setDueDate(dueDate);
        taskRepository.save(task);
        return "redirect:/";
    }

    @PostMapping("/tasks/delete/{id}")
    public String deleteTask(@PathVariable Long id){
        taskRepository.deleteById(id);
        return "redirect:/";
    }

}
