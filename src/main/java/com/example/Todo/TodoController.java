package com.example.Todo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//@RestController
//@RequestMapping("/todo")
//public class TodoController {
//    @Autowired
//    TodoService service;
//    //create user
//    @PostMapping("/new")
//    @GetMapping("/getAll")
//    public List<Todo> getAllTask(){
//        return service.getAllTask();
//    }
//    @GetMapping("/get/{id}")
//    public Todo getTaskById(@PathVariable Long id){
//        return service.getTaskById(id);
//    }
//    @PostMapping("/new")
//    public Todo saveTask(@RequestBody Todo t){
//        return service.saveTask(t);
//    }
//    @PutMapping("/update")
//    public Todo updateTask(@PathVariable long id,@RequestBody Todo t){
//        return service.updateTask(id,t);
//    }
//    @DeleteMapping("/remove/{id}")
//    public void deleteTask(@PathVariable long id){
//        service.deleteTask(id);
//    }
//}

@RestController
@RequestMapping("/todo")
public class TodoController {

    @Autowired
    private TodoRepository TodoRepository;


    @PostMapping("/new")
    public Todo saveTask(@RequestBody Todo todo) {
        return TodoRepository.save(todo);
    }


    @GetMapping("/getAll")
    public List<Todo> getAllTask() {
        return TodoRepository.findAll();
    }


    @GetMapping("/get/{id}")
    public Todo getTaskById(@PathVariable long id) {
        return TodoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Todo not found"));
    }


    @PutMapping("/update/{id}")
    public Todo updateTask(@PathVariable long id,
                           @RequestBody Todo t) {

        Todo existing = TodoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Todo not found"));

        existing.setTask(t.getTask());
        existing.setCompleted(t.isCompleted());

        return TodoRepository.save(existing);
    }
}