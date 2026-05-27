package com.crud.employee.controller;

import com.crud.employee.dto.JobRequest;
import com.crud.employee.dto.JobResponse;
import com.crud.employee.service.JobService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/jobs")
public class JobController {

    private final JobService jobService;

    public JobController(JobService jobService) {
        this.jobService = jobService;
    }

    @PostMapping
    public ResponseEntity<JobResponse> createJob(@RequestBody JobRequest req) {
        JobResponse resp = jobService.createJob(req);
        return ResponseEntity.ok(resp);
    }

    @GetMapping
    public ResponseEntity<List<JobResponse>> listJobs() {
        return ResponseEntity.ok(jobService.listJobs());
    }
}
