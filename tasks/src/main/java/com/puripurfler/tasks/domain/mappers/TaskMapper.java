package com.puripurfler.tasks.domain.mappers;

import com.puripurfler.tasks.domain.dto.TaskDto;
import com.puripurfler.tasks.domain.entities.Task;

public interface TaskMapper {
     Task fromDto(TaskDto taskDto);//dto to task
     TaskDto toDto(Task  task); // task to dto
}
