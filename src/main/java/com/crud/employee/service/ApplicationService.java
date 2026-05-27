package com.crud.employee.service;

import com.crud.employee.dto.ApplicationRequest;
import com.crud.employee.dto.ApplicationResponse;
import com.crud.employee.model.ApplicationEntity;
import com.crud.employee.model.Job;
import com.crud.employee.repository.ApplicationRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ApplicationService {

    private final ApplicationRepository applicationRepository;
    private final JobService jobService;

    public ApplicationService(ApplicationRepository applicationRepository, JobService jobService) {
        this.applicationRepository = applicationRepository;
        this.jobService = jobService;
    }

    public ApplicationResponse apply(ApplicationRequest req) {
        // prevent duplicate
        if (applicationRepository.existsByStudentIdAndJobId(req.getStudentId(), req.getJobId())) {
            return null;
        }

        Job job = jobService.findById(req.getJobId());
        if (job == null) return null;

        ApplicationEntity a = new ApplicationEntity();
        a.setStudentId(req.getStudentId());
        a.setJob(job);
        a.setApplicationDate(LocalDate.now());
        a.setStatus("APPLIED");

        ApplicationEntity saved = applicationRepository.save(a);
        return toResponse(saved);
    }

    public List<ApplicationResponse> listApplications() {
        return applicationRepository.findAll().stream().map(this::toResponse).collect(Collectors.toList());
    }

    private ApplicationResponse toResponse(ApplicationEntity a) {
        return new ApplicationResponse(a.getId(), a.getStudentId(), a.getJob() != null ? a.getJob().getId() : null, a.getApplicationDate(), a.getStatus());
    }
}
