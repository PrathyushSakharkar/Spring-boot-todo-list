package com.project.service;

import java.util.List;

import com.project.entity.Task;

public interface ToDoService {

	List<Task> getAllTasks();

	void addTitle(String title);

	void deleteTaskById(Long id);

	void toggleTaskById(Long id);

}
