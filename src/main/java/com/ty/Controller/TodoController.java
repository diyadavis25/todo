package com.ty.Controller;

import java.util.List;

import org.hibernate.cache.spi.support.AbstractReadWriteAccess.Item;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.ty.Model.TodoItem;
import com.ty.Repository.TodoItemRepository;

@Controller
@RequestMapping("/todos")
public class TodoController {

    private final TodoItemRepository todoItemRepository;

    public TodoController(TodoItemRepository todoItemRepository) {
        this.todoItemRepository = todoItemRepository;
    }

    @GetMapping
    public String listTodos(Model model) {
        List<Item> todos = todoItemRepository.findAll();
        model.addAttribute("todos", todos);
        model.addAttribute("todoItem", new TodoItem());
        return "todos";
    }

    @PostMapping
    public String addTodo(@ModelAttribute TodoItem todoItem) {
        todoItem.setCompleted(false);
        todoItemRepository.save(todoItem);
        return "redirect:/todos";
    }

    @PostMapping("/{id}/toggle")
    public String toggleTodo(@PathVariable Long id) {
        Item todoItem = todoItemRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("TodoItem not found"));
        todoItem.setCompleted(!todoItem.isCompleted());
        todoItemRepository.save(todoItem);
        return "redirect:/todos";
    }

    @PostMapping("/{id}/delete")
    public String deleteTodo(@PathVariable Long id) {
        todoItemRepository.deleteById(id);
        return "redirect:/todos";
    }
}
