package com.todoapp.todo.controller;

import com.todoapp.todo.common.ApiResponse;
import com.todoapp.todo.dto.AssignTaskRequestDTO;
import com.todoapp.todo.dto.TaskRequest;
import com.todoapp.todo.dto.TaskResponse;
import com.todoapp.todo.enums.TaskPriority;
import com.todoapp.todo.enums.TaskStatus;
import com.todoapp.todo.service.TaskExportService;
import com.todoapp.todo.service.TaskService;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.time.LocalDate;
import java.util.UUID;

@RestController
@RequestMapping("/tasks")
@RequiredArgsConstructor
public class TaskController {
    private final TaskService taskService;
    private final TaskExportService taskExportService;

    @PostMapping
    public ResponseEntity<TaskResponse> createTask(@Valid @RequestBody TaskRequest taskRequest) {
        TaskResponse taskResponse = taskService.createTask(taskRequest);
        return new ResponseEntity<>(taskResponse, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<Page<TaskResponse>>> listTasks(@RequestParam(required = false) Boolean completed,
                                @RequestParam(required = false) String title,
                                @RequestParam(required = false) LocalDate fromDate,
                                @RequestParam(required = false) LocalDate toDate,
                                @RequestParam(required = false) TaskPriority priority,
                                @RequestParam(required = false) TaskStatus status,
                                @PageableDefault(size = 10,page = 0) Pageable pageable) {
        Page<TaskResponse> page = taskService.getAll(completed,title,fromDate,toDate,priority,status,pageable);
        return new ResponseEntity<>(
                ApiResponse.<Page<TaskResponse>>builder()
                        .success(true)
                        .message("Task created successfully")
                        .data(page)
                        .build(),
                HttpStatus.CREATED
        );
    }

    @GetMapping("/{uuid}")
    public ResponseEntity<ApiResponse<TaskResponse>> listByUuid(@PathVariable UUID uuid){
        TaskResponse taskResponse = taskService.getByUuid(uuid);
        return new ResponseEntity<>(ApiResponse.<TaskResponse>builder()
                .success(true)
                .message("Records fetched succesfully")
                .data(taskResponse)
                .build(), HttpStatus.OK);
    }

    @PatchMapping("/{uuid}/complete")
    public ResponseEntity<ApiResponse<TaskResponse>> complete(@PathVariable UUID uuid) {
        TaskResponse taskResponse = taskService.markAsCompleted(uuid);
        return new ResponseEntity<>(ApiResponse.<TaskResponse>builder()
                .success(true)
                .message("Records fetched succesfully")
                .data(taskResponse)
                .build(), HttpStatus.OK);
    }

    @PutMapping("/{uuid}")
    public ResponseEntity<ApiResponse<TaskResponse>> updateTask(@Valid @RequestBody TaskRequest taskRequest, @PathVariable UUID uuid){
        TaskResponse taskResponse = taskService.update(taskRequest,uuid);
        return new ResponseEntity<>(ApiResponse.<TaskResponse>builder()
                .success(true)
                .message("Records fetched succesfully")
                .data(taskResponse)
                .build(), HttpStatus.OK);
    }

    @DeleteMapping("/{uuid}")
    public ResponseEntity<Void> delete(@PathVariable UUID uuid) {
        taskService.delete(uuid);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{uuid}/assign")
    public ResponseEntity<ApiResponse<TaskResponse>> assignTask(@PathVariable UUID uuid, @Valid @RequestBody AssignTaskRequestDTO request){
        TaskResponse taskResponse = taskService.assign(uuid,request);
        return new ResponseEntity<>(ApiResponse.<TaskResponse>builder()
                .success(true)
                .message("Task assigned to a user")
                .data(taskResponse)
                .build(),HttpStatus.OK);
    }

    /** GET /api/tasks/export — returns tasks.csv */
    @GetMapping("/export")
    public void exportCsv(HttpServletResponse response) throws IOException {
        taskExportService.exportToCsv(response);
    }
}
