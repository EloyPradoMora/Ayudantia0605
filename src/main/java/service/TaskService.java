package service;

import entity.Task;
import org.springframework.stereotype.Service;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class TaskService {
    private final ConcurrentHashMap<Long, Task> material= new ConcurrentHashMap<>();
    private final AtomicLong idCounter= new AtomicLong();

    public Task save(Task task) {
        if (task == null){
            task.setId(idCounter.getAndIncrement());
        }
        material.put(task.getId(), task);
        return task;
    }
}