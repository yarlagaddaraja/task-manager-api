package com.raja.task_manager_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.raja.task_manager_api.entity.Task;

public interface TaskRepository extends JpaRepository<Task, Long> {

}