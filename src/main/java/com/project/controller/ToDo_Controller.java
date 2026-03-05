package com.project.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.project.entity.Task;
import com.project.service.ToDoService;


@Controller
//@RestController
public class ToDo_Controller {

	@Autowired
	private ToDoService todoService;
	
	
	@GetMapping
	public String getTasks(Model model) {
		
		List<Task> tasks = todoService.getAllTasks();
		
		model.addAttribute("tasks", tasks);
		
		return "tasks";
		
	}
	
	@PostMapping
	public String createTask(String title) {
		todoService.addTitle(title);
		
		return "redirect:/";
	}
	
	@GetMapping("/{id}/delete")
	public String deleteTasks(@PathVariable  Long id) {
		
		todoService.deleteTaskById(id);
		
		return "redirect:/";
		
	}
	
	
	@GetMapping("/{id}/toggle")
	public String toggleTasks(@PathVariable  Long id) {
		
		todoService.toggleTaskById(id);
		
		return "redirect:/";
		
	}
	
	
	
	
	
	
}
