package com.to_do_aap.to_do_aap.controller;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import com.to_do_aap.to_do_aap.model.ToDoModel;
import com.to_do_aap.to_do_aap.service.ToDoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/todos")
public class ToDoController {

    @Autowired // Injecting the TodoService
    private ToDoService toDoService; // Service layer to handle business logic

    @PostMapping
    public ToDoModel createTodo(@RequestBody ToDoModel todo){
    return toDoService.createTodo(todo); // Delegating the creation to the service layer
    }


    //get all todos API
@GetMapping("/getall")
public List<ToDoModel> getAllTodos() {
    return toDoService.getList();
}

}