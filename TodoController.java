package com.example.todo;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/todos")
public class TodoController {
    private final TodoRepository repo;

    public TodoController(TodoRepository repo) { this.repo = repo; }

    @GetMapping
    public List<Todo> all() { return repo.findAll(); }

    @PostMapping
    public Todo add(@Valid @RequestBody Todo todo) { return repo.save(todo); }

    @PatchMapping("/{id}/toggle")
    public Todo toggle(@PathVariable Long id) {
        Todo todo = repo.findById(id).orElseThrow();
        todo.setDone(!todo.isDone());
        return repo.save(todo);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { repo.deleteById(id); }
}
