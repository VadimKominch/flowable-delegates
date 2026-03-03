package org.example.controller;

import org.example.service.WorkflowService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/")
public class WorkflowController {

    private final WorkflowService workflowService;

    public WorkflowController(WorkflowService workflowService) {
        this.workflowService = workflowService;
    }

    @PostMapping("/start-process")
    public ResponseEntity<String> start(@RequestParam("assignee") String assignee) {
        String id = workflowService.startProcess(assignee);
        return ResponseEntity.ok(id);
    }

    @GetMapping("/tasks")
    public List<Map<String, String>> tasks(@RequestParam("assignee") String assignee) {
        return workflowService.getTasks(assignee).stream()
                .map(t -> Map.of("id", t.getId(), "name", t.getName()))
                .toList();
    }
}
