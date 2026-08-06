package com.raja.task_manager_api.controller;
import org.springframework.web.bind.annotation.RequestMapping;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.raja.task_manager_api.service.TaskService;
import com.raja.task_manager_api.entity.*;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
@RestController
@RequestMapping("/api/tasks")
public class TaskController {
private final TaskService taskService;
public TaskController(TaskService taskService) {
	this.taskService=taskService;
}
@PostMapping
public ResponseEntity<Task> createTask(@Valid @RequestBody Task task){
 Task createTask=taskService.createTask(task);
	return ResponseEntity.status(201).body(createTask);
}
@GetMapping
public List<Task> getAllTasks(){
	return taskService.getAllTasks();
	}
@GetMapping("/{id}")
public ResponseEntity<Task> getTaskById(@PathVariable Long id){
	return taskService.getTaskById(id)
			.map(ResponseEntity::ok)
			.orElseGet(()-> ResponseEntity.notFound().build());
}
@PutMapping("/{id}")
public ResponseEntity<Task> updateTask(
		@PathVariable Long id,
		@Valid@RequestBody Task task){
	try {
		Task updatedTask=taskService.updateTask(id, task);
		return ResponseEntity.ok(updatedTask);
	}
	catch(RuntimeException e) {
		return ResponseEntity.notFound().build();
	}
}
@DeleteMapping("/{id}")
public ResponseEntity<Void> deleteTask(@PathVariable Long id){
	try {
		taskService.deletetask(id);
		return ResponseEntity.noContent().build();
	}
	catch(RuntimeException e){
		return ResponseEntity.notFound().build();
	}
}
}
