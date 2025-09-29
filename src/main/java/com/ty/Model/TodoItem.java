package com.ty.Model;

import jakarta.persistence.*;

@Entity
@Table(name = "todo_items")
public class TodoItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;  // use consistent field name 'id'

    private String title;  // Use either title or description, not both

    private boolean completed;  // use consistent field name 'completed'

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    // Default constructor
    public TodoItem() {}

    // Constructor with title parameter
    public TodoItem(String title) {
        this.title = title;
        this.completed = false;
    }

    // Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {  // Use 'title' consistently
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
