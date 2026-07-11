package com.smarthire.service;

import com.smarthire.dto.TaskRequest;
import com.smarthire.dto.TaskResponse;
import com.smarthire.exception.ResourceNotFoundException;
import com.smarthire.model.OnboardingBatch;
import com.smarthire.model.Task;
import com.smarthire.model.TaskStatus;
import com.smarthire.model.User;
import com.smarthire.repository.BatchRepository;
import com.smarthire.repository.TaskRepository;
import com.smarthire.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;
    private final BatchRepository batchRepository;

    public TaskResponse createTask(TaskRequest request) {
        User assignedTo = userRepository.findById(request.assignedToId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with id: " + request.assignedToId()));

        OnboardingBatch batch = batchRepository.findById(request.batchId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Batch not found with id: " + request.batchId()));

        Task task = Task.builder()
                .title(request.title())
                .description(request.description())
                .status(TaskStatus.PENDING)
                .dueDate(request.dueDate())
                .assignedTo(assignedTo)
                .batch(batch)
                .build();

        return mapToResponse(taskRepository.save(task));
    }

    public TaskResponse getTaskById(Long id) {
        return mapToResponse(taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Task not found with id: " + id)));
    }

    public List<TaskResponse> getAllTasks() {
        return taskRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }
    public List<TaskResponse> getOverdueTasks() {
        return taskRepository.findOverdueTasks()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }
    public TaskResponse updateTaskStatus(Long id, TaskStatus newStatus) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Task not found with id: " + id));
        task.setStatus(newStatus);
        return mapToResponse(taskRepository.save(task));
    }

    public void deleteTask(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Task not found with id: " + id));
        taskRepository.delete(task);
    }

    private TaskResponse mapToResponse(Task task) {
        return new TaskResponse(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getStatus(),
                task.getDueDate(),
                task.getAssignedTo().getEmail(),
                task.getBatch().getBatchName()
        );
    }
}