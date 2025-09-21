package com.todoapp.todo.service;

import com.todoapp.todo.dto.AssignTaskRequestDTO;
import com.todoapp.todo.dto.TaskRequest;
import com.todoapp.todo.dto.TaskResponse;
import com.todoapp.todo.entity.Task;
import com.todoapp.todo.entity.User;
import com.todoapp.todo.enums.TaskPriority;
import com.todoapp.todo.enums.TaskStatus;
import com.todoapp.todo.exception.TaskNotFoundException;
import com.todoapp.todo.repository.TaskRepository;
import com.todoapp.todo.repository.UserRepository;
import com.todoapp.todo.utility.TaskMapper;
import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.time.LocalDate;
import java.util.*;
/**
 * Business service for Task operations
 * Write operations will be inside a Transactional context and will be roll backed for any run time exceptions
 * Read only methods are marked with readOnly = true to prevent dirty reads
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService{
    private final TaskRepository taskRepository;
    private final UserRepository userRepository;
    private static final String dueDate = "dueData";
    private final TaskMapper taskMapper;
    @CacheEvict(value = {"tasks"}, allEntries = true)
    @Transactional
    public TaskResponse createTask(TaskRequest taskRequest) {
        log.info("Creating task for user: {}",taskRequest.getUserUuid());
        User user = userRepository.findByUuid(taskRequest.getUserUuid()).orElseThrow(() -> new RuntimeException("User not found for uuid"));

        Task task = Task.builder()
                .title(taskRequest.getTitle())
                .description(taskRequest.getDescription())
                .dueDate(taskRequest.getDueDate())
                .completed(false)
                .user(user)
                .priority(taskRequest.getPriority())
                .status(taskRequest.getStatus())
                .build();
        log.debug("Persisted task entity: {}",task);
        return taskMapper.toDto(taskRepository.save(task));
    }

    /**
     * Retrieve a paginated list with the following non mandatory query parameters
     * @param completed
     * @param title
     * @param fromDate
     * @param toDate
     * @param priority
     * @param status
     * @param pageable
     * @return
     */
    @Cacheable(
            value = "tasks",
            key = "T(java.util.Objects).hash(#completed, #title, #fromDate, #toDate, #priority, #status, #pageable)"
    )
    @Transactional(readOnly = true)
    public Page<TaskResponse> getAll(Boolean completed, String title, LocalDate fromDate, LocalDate toDate, TaskPriority priority, TaskStatus status, Pageable pageable) {
        log.debug("Find all tasks by Completed: {} Title: {} fromDate: {} toDate: {} priority: {} status: {}",completed,title,fromDate,toDate,priority,status);
        return taskRepository.findAll((root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if(completed != null){
                predicates.add(cb.equal(root.get("completed"),completed));
            }

            predicates.add(cb.isFalse(root.get("deleted")));

            if(StringUtils.hasText(title)){
                predicates.add(cb.like(cb.lower(root.get("title")),"%" + title.toLowerCase() + "%"));
            }

            if(priority != null){
                predicates.add(cb.equal(root.get("priority"),priority));
            }

            if(status != null){
                predicates.add(cb.equal(root.get("status"),status));
            }

            if(fromDate != null && toDate != null){
                predicates.add(cb.between(root.get(dueDate),fromDate,toDate));
            }
            else if(fromDate != null){
                predicates.add(cb.greaterThanOrEqualTo(root.get(dueDate),fromDate));
            }
            else if(toDate != null){
                predicates.add(cb.lessThanOrEqualTo(root.get(dueDate),toDate));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        },pageable).map(taskMapper::toDto);
    }

    /**
     * Mark the task as completed
     * @param uuid
     * @return
     */
    @CacheEvict(value = {"tasks", "taskByUuid"}, key = "#uuid")
    @Transactional(readOnly = true)
    public TaskResponse markAsCompleted(UUID uuid) {
        log.info("Mark task as completed {}",uuid);
        Optional<Task> optionalTask = taskRepository.findByUuid(uuid);
        if(optionalTask.isEmpty()){
            throw new TaskNotFoundException(uuid);
        }
        Task task = optionalTask.get();
        task.setCompleted(true);
        log.debug("Persisting task: {}",task);
        return taskMapper.toDto(taskRepository.save(task));
    }

    /**
     * Soft delete
     * @param uuid
     */
    @CacheEvict(value = {"tasks", "taskByUuid"}, key = "#uuid")
    @Transactional
    public void delete(UUID uuid) {
        log.info("Soft deletion: ",uuid);
        Task task = taskRepository.findByUuid(uuid).orElseThrow(() -> new TaskNotFoundException(uuid));
        task.setDeleted(true);
        taskRepository.save(task);
        log.debug("Persisting task: {}",task);
    }

    /**
     * Read a task by id
     * @param id
     * @return
     */
    @Transactional
    public TaskResponse getById(Long id) {
        Optional<Task> optionalTask = taskRepository.findById(id);
        if(optionalTask.isEmpty()){
            throw new TaskNotFoundException(id);
        }
        Task task = optionalTask.get();
        return taskMapper.toDto(task);
    }

    /**
     * Read a task by uuid
     * @param uuid
     * @return
     */
    @Cacheable(value = "taskByUuid", key = "#uuid")
    @Transactional(readOnly = true)
    public TaskResponse getByUuid(UUID uuid){
        Optional<Task> optionalTask = taskRepository.findByUuid(uuid);
        if(optionalTask.isEmpty()){
            throw new TaskNotFoundException(uuid);
        }
        Task task = optionalTask.get();
        return taskMapper.toDto(task);
    }

    /**
     * Update existing task attributes by uuid
     * @param taskRequest
     * @param uuid
     * @return
     */
    @CacheEvict(value = {"tasks", "taskByUuid"}, key = "#uuid")
    @Transactional
    public TaskResponse update(TaskRequest taskRequest, UUID uuid) {
        log.info("Update a task: {}",uuid);
        Optional<Task> optionalTask = taskRepository.findByUuid(uuid);
        if(optionalTask.isEmpty()){
            throw new TaskNotFoundException(uuid);
        }
        Task task = optionalTask.get();
        task.setTitle(taskRequest.getTitle());
        task.setDescription(taskRequest.getDescription());
        task.setDueDate(taskRequest.getDueDate());
        task.setStatus(taskRequest.getStatus());
        task.setPriority(taskRequest.getPriority());
        return taskMapper.toDto(taskRepository.save(task));
    }

    /**
     * Assign a task to a user
     * @param taskUuid
     * @param request
     * @return
     */
    @CacheEvict(value = {"tasks", "taskByUuid"}, key = "#taskUuid")
    @Transactional
    public TaskResponse assign(UUID taskUuid, AssignTaskRequestDTO request) {
        log.info("Assign task to a user: {} {}",taskUuid,request.getUserUuid());
        User user = userRepository.findByUuid(request.getUserUuid()).orElseThrow(() -> new RuntimeException("User not found"));
        Task task = taskRepository.findByUuid(taskUuid).orElseThrow(() -> new TaskNotFoundException(taskUuid));

        if(task.getUser() != null){
            log.error("Task already assigned to a user: {}",task.getUser().getUuid());
            throw new RuntimeException("Task already assigned to a user");
        }
        task.setUser(user);
        return taskMapper.toDto(taskRepository.save(task));
    }
}
