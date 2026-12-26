package org.example.service.impl;

import org.example.model.StatusTask;
import org.example.model.Task;
import org.example.service.TaskList;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

public class TaskListImpl implements TaskList {
    private final AtomicLong sequence = new AtomicLong(0L);
    private final Map<Long, Task> taskList= new HashMap<>();

    @Override
    public Iterable<Task> findAll() {
        return taskList.values();
    }

    @Override
    public Task findById(Long id) {
        return id == null ? null : taskList.get(id);
    }

    @Override
    public void createTask(String name, String description) {
        Long id = sequence.incrementAndGet();
        taskList.put(id, new Task(name, description));
    }

    @Override
    public void completeTask(Long id) {
        if(!taskList.containsKey(id) && id!= null) {
            System.out.println("Não existe tarefa com esse Id");
            return;
        }
        Task t = taskList.get(id);
        if(t.getStatus().equals(StatusTask.Complete)){
            System.out.println("Esta tarefa já foi concluida");
        } else{
            t.setStatus(StatusTask.Complete);
        }
    }

    @Override
    public void deleteTask(Long id) {

        if(taskList.containsKey(id) && id != null){
            taskList.remove(id);
        }
    }

}
