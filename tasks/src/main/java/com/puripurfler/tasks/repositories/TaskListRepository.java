package com.puripurfler.tasks.repositories;

import com.puripurfler.tasks.domain.entities.Task;
import com.puripurfler.tasks.domain.entities.TaskList;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface TaskListRepository extends JpaRepository<TaskList, UUID> {
}
