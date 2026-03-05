package com.project.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.entity.Task;

public interface TodoRepo extends JpaRepository<Task, Long>{

}
