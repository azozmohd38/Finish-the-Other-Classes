package com.cl.demo.services;

import com.cl.demo.DemoApplication;
import com.cl.demo.entities.Task;
import com.cl.demo.requestobjects.TaskCreateRequest;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class TaskService {

    public static final String TASK_SAVED = "Task saved";
    public static final String TASK_TITLE_REQUIRED = "Task title is required";

    public Map<String, String> addTask(TaskCreateRequest requestObj) {

        Map<String, String> response = new HashMap<>();

        if (requestObj.getTitle() == null || requestObj.getTitle().isBlank()) {
            response.put("error", TASK_TITLE_REQUIRED);
            return response;
        }

        Task task = new Task();
        task.setId(UUID.randomUUID());
        task.setIsActive(Boolean.TRUE);
        task.setCreatedDate(new Date());
        task.setTaskNumber(generateTaskNumber());

        task.setTitle(requestObj.getTitle());
        task.setDescription(requestObj.getDescription());
        task.setTaskStatus(requestObj.getTaskStatus());
        task.setIsAssigned(requestObj.getIsAssigned());

        Boolean result = DemoApplication.Task_List.add(task);

        if (result) {
            response.put("response", TASK_SAVED);
        }
        return response;
    }

