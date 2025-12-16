package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.demo.entity.Todo;
import com.example.demo.service.TodoService;

@Controller
@RequestMapping("/")
public class TodoController {

	@Autowired
	private TodoService todoService;
	
	
	@GetMapping("/new-todo")
	public String todoForm(Model model) {
		model.addAttribute("todo", new Todo());
		return "todoForm";
	}
	
	@PostMapping("/save")
	public String saveTodo(@ModelAttribute Todo todo) {
		todoService.saveTodo(todo);
		return "redirect:/";
	}
	
	@GetMapping("/")
	public String listAllTodo(Model model) {
		model.addAttribute("todos", todoService.getAllList());
		return "home";
	}
	
	@GetMapping("todos/edit/{id}")
	public String editTodo(@PathVariable Long id, Model model) {
		Todo todo = todoService.getTodoById(id);
		model.addAttribute("todo",todo);
		return "todoForm";
	}
	
	@PostMapping("/todos/update")
	public String updateTodo(@ModelAttribute Todo todo) {
		todoService.updateTodo(todo);
		return "redirect:/";
	}
	
	@GetMapping("/todos/delete/{id}")
	public String deleteTodo(@PathVariable Long id) {
		todoService.deleteTodo(id);
		return "redirect:/";
	}
}
