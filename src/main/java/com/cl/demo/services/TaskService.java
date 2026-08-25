package com.cl.demo.services;

import com.cl.demo.DemoApplication;
import com.cl.demo.entities.Task;
import com.cl.demo.requestobjects.TaskCreateRequest;
import com.cl.demo.requestobjects.TaskUpdateRequest;
import com.cl.demo.utils.HelperUtils;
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

    public Task getTaskById(String uuid) {
        for (Task t : DemoApplication.Task_List) {
            if (t.getId().toString().equals(uuid) && t.getIsActive()) {
                return t;
            }
        }
        return new Task();
    }

    public List<Task> getAllTasks() {
        List<Task> resultList = new ArrayList<>();
        for (Task t : DemoApplication.Task_List) {
            if (t.getIsActive()) {
                resultList.add(t);
            }
        }
        return resultList;
    }

    public Task updateTask(TaskUpdateRequest updateObj) {
        Task task = getTaskById(updateObj.getUuid());
        if (task == null || task.getId() == null || !task.getIsActive()) {
            return task;
        }
        DemoApplication.Task_List.remove(task);

        if (updateObj.getTitleToUpdate() != null) {
            task.setTitle(HelperUtils.compare(task.getTitle(), updateObj.getTitleToUpdate()));
        }
        if (updateObj.getDescriptionToUpdate() != null) {
            task.setDescription(HelperUtils.compare(task.getDescription(), updateObj.getDescriptionToUpdate()));
        }
        if (updateObj.getTaskStatusToUpdate() != null) {
            task.setTaskStatus(updateObj.getTaskStatusToUpdate());
        }
        if (updateObj.getIsAssignedToUpdate() != null) {
            task.setIsAssigned(updateObj.getIsAssignedToUpdate());
        }
        task.setUpdatedDate(new Date());

        DemoApplication.Task_List.add(task);
        return task;
    }

    public Boolean deleteById(String uuid) {
        Task task = getTaskById(uuid);
        if (task == null || task.getId() == null || !task.getIsActive()) {
            return false;
        } else {
            DemoApplication.Task_List.remove(task);
            task.setIsActive(false);
            DemoApplication.Task_List.add(task);
            return true;
        }
    }

    public String generateTaskNumber() {
        String candidate;
        Set<String> existing = new HashSet<>();
        for (Task t : DemoApplication.Task_List) {
            existing.add(t.getTaskNumber());
        }
        Random random = new Random();
        do {
            candidate = "TASK-" + (1000 + random.nextInt(9000));
        } while (existing.contains(candidate));
        return candidate;
    }
}