package com.raja.task_manager_api.service;
import java.util.List;
import com.raja.task_manager_api.entity.Task;
import java.util.Optional;
import com.raja.task_manager_api.repository.TaskRepository;
import org.springframework.stereotype.Service;
@Service
public class TaskService {
private final TaskRepository taskRepository;
public TaskService(TaskRepository taskRepository) {
	this.taskRepository=taskRepository;
}
public Task createTask(Task task) {
	return taskRepository.save(task);
}
public List<Task> getAllTasks(){
	return taskRepository.findAll();
}
public Optional<Task> getTaskById(Long id){
	return taskRepository.findById(id);
}
public Task updateTask(Long id,Task updatedTask) {
	Task existingTask=taskRepository.findById(id)
			.orElseThrow(() -> new RuntimeException("task not found"));
	existingTask.setTitle(updatedTask.getTitle());
	existingTask.setDescription(updatedTask.getDescription());
	existingTask.setStatus(updatedTask.getStatus());
	existingTask.setDueDate(updatedTask.getDueDate());
	
	return taskRepository.save(existingTask);
	
}
public void deletetask(Long id) {
	if(!taskRepository.existsById(id)) {
		throw new RuntimeException("Task not found");
	}
	taskRepository.deleteById(id);
}

}
