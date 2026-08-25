package com.cl.demo.responseobjects;

import com.cl.demo.entities.Task;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class TaskUpdateResponse {

    String taskId;
    String title;
    String description;
    String taskNumber;
    String taskStatus;
    String dueDate;
    Boolean isAssigned;

}