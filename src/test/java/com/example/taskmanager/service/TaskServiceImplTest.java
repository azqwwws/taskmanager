package com.example.taskmanager.service;

import com.example.taskmanager.exception.TaskNotFoundException;
import com.example.taskmanager.model.Task;
import com.example.taskmanager.repository.TaskRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TaskServiceImplTest {

    @Mock
    private TaskRepository repository;

    @InjectMocks
    private TaskServiceImpl service;

    @Test
    void shouldReturnAllTasks() {
        Task task = new Task("Test", "Desc");
        when(repository.findAll()).thenReturn(List.of(task));

        List<Task> result = service.findAll();

        assertThat(result).isNotEmpty();
        assertThat(result.size()).isEqualTo(1);
    }

    @Test
    void shouldReturnTaskById() {
        Task task = new Task("Test", "Desc");
        when(repository.findById(1L)).thenReturn(Optional.of(task));

        Task result = service.findById(1L);

        assertThat(result.getTitle()).isEqualTo("Test");
    }

    @Test
    void shouldThrowExceptionWhenTaskNotFound() {
        when(repository.findById(1L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.findById(1L))
                .isInstanceOf(TaskNotFoundException.class);
    }

    @Test
    void shouldSaveTask() {
        Task task = new Task("New", "Task");
        when(repository.save(task)).thenReturn(task);

        Task saved = service.save(task);

        assertThat(saved).isNotNull();
        verify(repository).save(task);
    }

    @Test
    void shouldDeleteTask() {
        service.delete(1L);
        verify(repository).deleteById(1L);
    }
}
