package com.to_do_aap.to_do_aap.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import com.to_do_aap.to_do_aap.model.ToDoModel;


@Service
public class ToDoService{

    private List<ToDoModel> list = new ArrayList<>(); // In-memory list to store todos temporarily

    // Method to create a new todo

    public ToDoModel createTodo(ToDoModel todo) {
        list.add(todo);
        return todo;
    }

    // Method to get all todos
    public List<ToDoModel> getList() {
        return list;
    }
}