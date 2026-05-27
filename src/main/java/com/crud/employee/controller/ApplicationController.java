package com.crud.employee.controller;

import com.crud.employee.dto.ApplicationRequest;
import com.crud.employee.dto.ApplicationResponse;
import com.crud.employee.service.ApplicationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/applications")
public class ApplicationController {

    private final ApplicationService applicationService;

    public ApplicationController(ApplicationService applicationService) {
        this.applicationService = applicationService;
    }

    @PostMapping("/apply")
    public ResponseEntity<?> apply(@RequestBody ApplicationRequest req) {
        ApplicationResponse resp = applicationService.apply(req);
        if (resp == null) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Duplicate application or job not found");
        }
        return ResponseEntity.ok(resp);
    }

    @GetMapping
    public ResponseEntity<List<ApplicationResponse>> list() {
        return ResponseEntity.ok(applicationService.listApplications());
    }
}
