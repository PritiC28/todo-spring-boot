package com.example.TodoApplication.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.TodoApplication.Entity.TodoEntity;
import com.example.TodoApplication.Exception.ResourceNotFoundException;
import com.example.TodoApplication.Repository.TodoRepository;
import com.example.TodoApplication.Service.TodoService;

@RestController
@RequestMapping("/api/todos")
public class TodoController {

    private final TodoRepository todoRepository;

    @Autowired
    TodoService todoService;

    TodoController(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    //create Todo
    @PostMapping
    public TodoEntity createTodo(@RequestBody TodoEntity todo){
        return todoRepository.save(todo);
    }

    //get all ttodo
    public List<TodoEntity> getAllTodos(){
        return todoService.getAllTodos();
    }

    // Get Todo by ID
    @GetMapping("/{id}")
    public Optional<TodoEntity> getTodoById(@PathVariable Long id) {
        return todoService.getTodoById(id);
    }


    // Update Todo
    @PutMapping("/{id}")
    public TodoEntity updateTodo(@PathVariable Long id, @RequestBody TodoEntity todoDetails) {
        return todoService.updateTodo(id, todoDetails);
    }

    // Delete Todo
    @DeleteMapping("/{id}")
    public String deleteTodo(@PathVariable Long id) {
        todoService.deleteTodo(id);
        return "Todo deleted with id: " + id;
    }
}
