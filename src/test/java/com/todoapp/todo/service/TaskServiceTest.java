package com.todoapp.todo.service;

import com.todoapp.todo.dto.TaskRequest;
import com.todoapp.todo.dto.TaskResponse;
import com.todoapp.todo.entity.Task;
import com.todoapp.todo.entity.User;
import com.todoapp.todo.enums.TaskPriority;
import com.todoapp.todo.enums.TaskStatus;
import com.todoapp.todo.exception.TaskNotFoundException;
import com.todoapp.todo.repository.TaskRepository;
import com.todoapp.todo.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.junit.jupiter.api.Test;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class TaskServiceTest {

    @Mock
    private TaskRepository taskRepository;
    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private TaskServiceImpl taskService;

    @BeforeEach
    void setUp(){
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testCreateTask() {
        TaskRequest taskRequest = new TaskRequest();
        taskRequest.setDescription("Test task desc");
        taskRequest.setTitle("Test task");
        taskRequest.setDueDate(LocalDate.now().plusDays(1));
        taskRequest.setPriority(TaskPriority.MEDIUM);
        taskRequest.setStatus(TaskStatus.TODO);

        Task task = new Task();
        task.setCompleted(false);
        task.setDescription(taskRequest.getDescription());
        task.setTitle(taskRequest.getTitle());
        task.setDueDate(taskRequest.getDueDate());
        task.setPriority(taskRequest.getPriority());
        task.setStatus(taskRequest.getStatus());
        task.setDeleted(false);
        UUID userUuid = UUID.randomUUID();
        task.setUuid(userUuid);
        taskRequest.setUserUuid(userUuid);
        User user = User.builder()
                .uuid(userUuid)
                .build();
        task.setUser(user);
        when(userRepository.findByUuid(any())).thenReturn(Optional.of(user));
        when(taskRepository.save(any(Task.class))).thenReturn(task);

        TaskResponse result = taskService.createTask(taskRequest);

        assertNotNull(result);
        assertEquals("Test task",result.getTitle());
        assertEquals("Test task desc",result.getDescription());
        assertFalse(result.getCompleted());

        verify(userRepository).findByUuid(userUuid);
        verify(taskRepository,times(1)).save(any(Task.class));
    }

    @Test
    public void getAllTasks(){
        UUID uuid1 = UUID.randomUUID();
        UUID uuid2 = UUID.randomUUID();
        while(uuid1.equals(uuid2)){
            uuid2 = UUID.randomUUID();
        }
        User user = new User();
        Task task1 = new Task(1L,uuid1,"Title1","Description1",LocalDate.now().plusDays(1),false,false,LocalDate.now(),null,user, TaskPriority.MEDIUM, TaskStatus.TODO);
        Task task2 = new Task(2L,uuid2,"Title2","Description2",LocalDate.now().plusDays(2),false,false,LocalDate.now(),null,user, TaskPriority.MEDIUM, TaskStatus.TODO);

        Page<Task> page = new PageImpl<>(List.of(task1,task2));
        Pageable pageable = PageRequest.of(0,10);

        when(taskRepository.findAll(any(Specification.class), eq(pageable))).thenReturn(page);
        Page<TaskResponse> result = taskService.getAll(null, null, null, null, null, null, pageable);

        assertEquals(2, result.getContent().size());
    }

    @Test
    public void testMarkAsCompleted(){
        UUID uuid = UUID.randomUUID();
        UUID userUuid = UUID.randomUUID();
        User user = User.builder()
                .uuid(userUuid)
                .build();
        Task task = new Task(1L,uuid,"Title1","Description1",LocalDate.now().plusDays(1),false,false,LocalDate.now(),null,user,TaskPriority.MEDIUM,TaskStatus.TODO);
        when(taskRepository.findByUuid(uuid)).thenReturn(Optional.of(task));
        when(taskRepository.save(any(Task.class))).thenAnswer(i -> i.getArgument(0));
        TaskResponse updated = taskService.markAsCompleted(uuid);
        assertTrue(updated.getCompleted());
        verify(taskRepository).save(task);
    }

    @Test
    public void testSoftDeletion(){
        UUID uuid = UUID.randomUUID();
        UUID userUuid = UUID.randomUUID();
        User user = User.builder()
                .uuid(userUuid)
                .build();
        Task task = new Task(1L,uuid,"Title1","Description1",LocalDate.now().plusDays(1),false,false,LocalDate.now(),null,user,TaskPriority.MEDIUM,TaskStatus.TODO);
        when(taskRepository.findByUuid(uuid)).thenReturn(Optional.of(task));
        when(taskRepository.save(any(Task.class))).thenAnswer(i -> i.getArgument(0));

        taskService.delete(uuid);
        assertTrue(task.isDeleted());
        verify(taskRepository).save(task);

    }

    @Test
    public void testSoftDeleteThrowsWhenNotFound(){
        UUID uuid = UUID.randomUUID();
        when(taskRepository.findByUuid(uuid)).thenReturn(Optional.empty());
        assertThrows(TaskNotFoundException.class,() -> taskService.delete(uuid));
        verify(taskRepository,never()).save(any());
    }

}
