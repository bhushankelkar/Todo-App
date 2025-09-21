package com.todoapp.todo.utility;

import com.todoapp.todo.dto.TaskResponse;
import com.todoapp.todo.entity.Task;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface TaskMapper {

    @Mapping(source = "user.uuid", target = "userUuid")
    TaskResponse toDto(Task task);
}
