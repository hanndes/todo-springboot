package com.handedereli.todo.controller;


import com.handedereli.todo.entity.Todo;
import com.handedereli.todo.service.TodoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/todo")
@RequiredArgsConstructor // final olan todoService icin
public class TodoController {

    //@Autowired (eski bir yontem)
   // private TodoService todoService;

    private final TodoService todoService;

    //@RequestBody, HTTP isteği gövdesinden (body) gelen JSON verisini, Java objesine otomatik olarak dönüştürmek için kullanılır.
    @PostMapping
    public ResponseEntity<Todo> createTodo(@RequestBody Todo todo) {
        Todo created = todoService.createTodo(todo);
        return ResponseEntity.status(HttpStatus.OK).body(created); // 200
    }

    //Bir URL’nin içindeki bir parçayı değişken gibi kullanmak istiyorsan, @PathVariable bunu yapmanı sağlar.
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTodo(@PathVariable Integer id) {
        todoService.deleteTodo(id); // varsa siler, yoksa service katmanında exception atar
        return ResponseEntity.noContent().build(); // 204 No Content
    }

    @PutMapping("/{id}")
    public ResponseEntity<Todo> updateTodo(@PathVariable Integer id, @RequestBody Todo updatedTodo) {
        Todo updated = todoService.updateTodo(id, updatedTodo);
        return ResponseEntity.ok(updated); // 200 OK
    }

    @GetMapping("/{id}")
    public ResponseEntity<Todo> getTodoById(@PathVariable Integer id) {
        Todo todo = todoService.getTodoById(id);
        return ResponseEntity.ok(todo); // 200 OK
    }

    @GetMapping
    public ResponseEntity<List<Todo>> getAllTodos() {
        List<Todo> todos = todoService.getAllTodos();
        return ResponseEntity.ok(todos); // 200 OK
    }



    /*Burda 200 dönüyordu.
    @PostMapping("/post")
    public Todo createTodo(@RequestBody Todo todo) {
        return todoService.createTodo(todo);
    }*/









}
