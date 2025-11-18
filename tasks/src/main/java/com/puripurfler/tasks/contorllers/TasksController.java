package com.puripurfler.tasks.contorllers;

import com.puripurfler.tasks.domain.dto.TaskDto;
import com.puripurfler.tasks.domain.entities.Task;
import com.puripurfler.tasks.domain.mappers.TaskMapper;
import com.puripurfler.tasks.services.TaskService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/task-lists/{taskListId}/tasks")
public class TasksController {

    private final TaskService taskService;
    private final TaskMapper taskMapper;

    public TasksController(TaskService taskService, TaskMapper taskMapper) {
        this.taskService = taskService;
        this.taskMapper = taskMapper;
    }

    // GET /api/task-lists/{taskListId}/tasks
    @GetMapping
    public List<TaskDto> listTasks(@PathVariable UUID taskListId) {
        return taskService.listTasks(taskListId)
                .stream()
                .map(taskMapper::toDto)
                .toList();
    }

    // GET /api/task-lists/{taskListId}/tasks/{taskId}
    @GetMapping("/{taskId}")
    public TaskDto getTask(
            @PathVariable UUID taskListId,
            @PathVariable UUID taskId
    ) {
        Task task = taskService.getTask(taskListId, taskId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Task not found"));

        return taskMapper.toDto(task);
    }

    // POST /api/task-lists/{taskListId}/tasks
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TaskDto createTask(
            @PathVariable UUID taskListId,
            @RequestBody TaskDto taskDto
    ) {
        Task createdTask = taskService.createTask(
                taskListId,
                taskMapper.fromDto(taskDto)
        );
        return taskMapper.toDto(createdTask);
    }

    // PUT /api/task-lists/{taskListId}/tasks/{taskId}
    @PutMapping("/{taskId}")
    public TaskDto updateTask(
            @PathVariable UUID taskListId,
            @PathVariable UUID taskId,
            @RequestBody TaskDto taskDto
    ) {
        Task updatedTask = taskService.updateTask(
                taskListId,
                taskId,
                taskMapper.fromDto(taskDto)
        );
        return taskMapper.toDto(updatedTask);
    }

    // DELETE /api/task-lists/{taskListId}/tasks/{taskId}
    @DeleteMapping("/{taskId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteTask(
            @PathVariable UUID taskListId,
            @PathVariable UUID taskId
    ) {
        taskService.deleteTask(taskListId, taskId);
    }
}
