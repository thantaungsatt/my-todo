package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Todo;
import com.example.demo.repository.TodoRepository;

@Service
public class TodoService {

	@Autowired
	private TodoRepository todoRepository;

	public Todo saveTodo(Todo todo) {
		return todoRepository.saveAndFlush(todo);
	}

	public List<Todo> getAllList() {
		return todoRepository.findAll();
	}

	public Todo getTodoById(Long id) {
		return todoRepository.findById(id).orElse(null);
	}
	
	public void updateTodo(Todo todo) {
		if (todoRepository.existsById(todo.getId())) {
			todo.setId(todo.getId());
			todoRepository.saveAndFlush(todo);
		}
	}
	
	public void deleteTodo(Long id) {
		todoRepository.deleteById(id);
	}
}
