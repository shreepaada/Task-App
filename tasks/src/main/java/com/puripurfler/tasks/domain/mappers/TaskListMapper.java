package com.puripurfler.tasks.domain.mappers;

import com.puripurfler.tasks.domain.dto.TaskListDto;
import com.puripurfler.tasks.domain.entities.TaskList;

public interface TaskListMapper {
    TaskList fromDto(TaskListDto taskListDto);
    TaskListDto toDto(TaskList tasklist);
}
