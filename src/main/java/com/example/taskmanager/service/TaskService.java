package com.example.taskmanager.service;

import com.example.taskmanager.model.Task;
import java.util.List;

public interface TaskService {

    List<Task> findAll();
    Task findById(Long id);
    Task update(Long id, Task task);

    Task save(Task task);
    void delete(Long id);
}
