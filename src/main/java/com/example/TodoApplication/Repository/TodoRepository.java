package com.example.TodoApplication.Repository;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.TodoApplication.Entity.TodoEntity;


public interface TodoRepository extends JpaRepository<TodoEntity, Long> {
    List<TodoEntity> findByTitle(String title);

}
