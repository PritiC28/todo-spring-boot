package com.example.TodoApplication.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.TodoApplication.Entity.TodoEntity;
import com.example.TodoApplication.Exception.ResourceNotFoundException;
import com.example.TodoApplication.Repository.TodoRepository;

import java.util.List;
import java.util.Optional;

@Service
public class TodoService {

    @Autowired
    private TodoRepository todoRepository;

    // Create / Save
    public TodoEntity createTodo(TodoEntity todo) {
        return todoRepository.save(todo);
    }

    // Get all Todos
    public List<TodoEntity> getAllTodos() {
        return todoRepository.findAll();
    }

    // Get one by ID
    public Optional<TodoEntity> getTodoById(Long id) {
        return todoRepository.findById(id);
    }

    // Update
    public TodoEntity updateTodo(Long id, TodoEntity todoDetails) {
        TodoEntity todo = todoRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Todo not found with id " + id));

        todo.setTitle(todoDetails.getTitle());
        todo.setDesc(todoDetails.getDesc());
        todo.setCompleted(todoDetails.isCompleted());

        return todoRepository.save(todo);
    }

    // Delete
    public void deleteTodo(Long id) {
    TodoEntity todo = todoRepository.findById(id)
            .orElseThrow(() ->
                    new ResourceNotFoundException("Todo not found with id " + id)
            );

    todoRepository.delete(todo);
}
}
