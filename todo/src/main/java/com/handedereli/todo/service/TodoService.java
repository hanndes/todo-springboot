package com.handedereli.todo.service;

import com.handedereli.todo.entity.Todo;
import com.handedereli.todo.repository.TodoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TodoService {

    private final TodoRepository todoRepository;

    public Todo createTodo(Todo todo) {

        return todoRepository.save(todo);
    }

    // Belirli id'li todo'yu sil
    public void deleteTodo(Integer id) {
        if (!todoRepository.existsById(id)) {
            throw new IllegalArgumentException("ID " + id + " ile Todo bulunamadı!");
        }
        todoRepository.deleteById(id);
    }

    // Belirli id'li todo'yu güncelle
    public Todo updateTodo(Integer id, Todo updatedTodo) {
        Todo existing = todoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("ID " + id + " ile Todo bulunamadı!"));

        existing.setName(updatedTodo.getName());
        existing.setDescription(updatedTodo.getDescription());
        existing.setCompleted(updatedTodo.isCompleted());
        existing.setUpdatedAt(LocalDateTime.now());

        return todoRepository.save(existing);
    }


    // Belirli id'li todo'yu getir
    public Todo getTodoById(Integer id) {
        return todoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("ID " + id + " ile Todo bulunamadı!"));
    }

    // Tüm todoları getir
    public List<Todo> getAllTodos() {
        return todoRepository.findAll();
    }
}
