/*
 * Copyright 2024 Conductor Authors.
 * <p>
 * Licensed under the Apache License, Version 2.0 (the "License"); you may not use this file except in compliance with
 * the License. You may obtain a copy of the License at
 * <p>
 * http://www.apache.org/licenses/LICENSE-2.0
 * <p>
 * Unless required by applicable law or agreed to in writing, software distributed under the License is distributed on
 * an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied. See the License for the
 * specific language governing permissions and limitations under the License.
 */
package com.netflix.conductor.rest.controllers;

import java.util.HashMap;
import java.util.Map;

import org.junit.Before;
import org.junit.Test;

import com.netflix.conductor.common.metadata.tasks.TaskResult;
import com.netflix.conductor.core.exception.NotFoundException;
import com.netflix.conductor.service.TaskService;

import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class TaskResourceUpdateByRefTest {

    private TaskService mockTaskService;
    private TaskResource taskResource;

    @Before
    public void before() {
        this.mockTaskService = mock(TaskService.class);
        this.taskResource = new TaskResource(mockTaskService, null);
    }

    @Test
    public void testUpdateTaskByRefName_Success() {
        String workflowId = "valid-workflow-id";
        String taskRefName = "valid-task-ref";
        TaskResult.Status status = TaskResult.Status.COMPLETED;
        String workerId = "worker1";
        Map<String, Object> output = new HashMap<>();
        output.put("key", "value");

        String taskId = "valid-task-id";
        when(mockTaskService.updateTask(workflowId, taskRefName, status, workerId, output))
                .thenReturn(taskId);

        String result = taskResource.updateTask(workflowId, taskRefName, status, workerId, output);
        assertEquals(taskId, result);
    }

    @Test(expected = NotFoundException.class)
    public void testUpdateTaskByRefName_WorkflowIdNotFound() {
        String workflowId = "non-existent-workflow-id";
        String taskRefName = "valid-task-ref";
        TaskResult.Status status = TaskResult.Status.COMPLETED;
        String workerId = "worker1";
        Map<String, Object> output = new HashMap<>();

        when(mockTaskService.updateTask(workflowId, taskRefName, status, workerId, output))
                .thenReturn(null);

        taskResource.updateTask(workflowId, taskRefName, status, workerId, output);
    }

    @Test(expected = NotFoundException.class)
    public void testUpdateTaskByRefName_TaskRefNameNotFound() {
        String workflowId = "valid-workflow-id";
        String taskRefName = "non-existent-task-ref";
        TaskResult.Status status = TaskResult.Status.COMPLETED;
        String workerId = "worker1";
        Map<String, Object> output = new HashMap<>();

        when(mockTaskService.updateTask(workflowId, taskRefName, status, workerId, output))
                .thenReturn(null);

        taskResource.updateTask(workflowId, taskRefName, status, workerId, output);
    }

    @Test(expected = NotFoundException.class)
    public void testUpdateTaskByRefName_BothNotFound() {
        String workflowId = "non-existent-workflow-id";
        String taskRefName = "non-existent-task-ref";
        TaskResult.Status status = TaskResult.Status.COMPLETED;
        String workerId = "worker1";
        Map<String, Object> output = new HashMap<>();

        when(mockTaskService.updateTask(workflowId, taskRefName, status, workerId, output))
                .thenReturn(null);

        taskResource.updateTask(workflowId, taskRefName, status, workerId, output);
    }
}
