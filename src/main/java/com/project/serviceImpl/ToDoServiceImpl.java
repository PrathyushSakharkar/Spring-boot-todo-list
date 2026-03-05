package com.project.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.entity.Task;
import com.project.repo.TodoRepo;
import com.project.service.ToDoService;

@Service
public class ToDoServiceImpl implements ToDoService{

	@Autowired
	private TodoRepo todorepo;
	
	@Override
	public List<Task> getAllTasks() {
		// TODO Auto-generated method stub
		
		return todorepo.findAll();
	}

	@Override
	public void addTitle(String title) {
		// TODO Auto-generated method stub
		Task task = new Task();
		task.setText(title);
		task.setComplete(false);
		todorepo.save(task);
	}

	@Override
	public void deleteTaskById(Long id) {
		// TODO Auto-generated method stub
		todorepo.deleteById(id);
	}

	@Override
	public void toggleTaskById(Long id) {
		// TODO Auto-generated method stub
		Task task = todorepo.findById(id).orElseThrow( ()-> new IllegalArgumentException("invalid task")  );
		
		task.setComplete(!task.isComplete());
		todorepo.save(task);
	}

}
