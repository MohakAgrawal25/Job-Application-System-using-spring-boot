package com.crud.employee.service;

import com.crud.employee.dto.JobRequest;
import com.crud.employee.dto.JobResponse;
import com.crud.employee.model.Job;
import com.crud.employee.repository.JobRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class JobService {

    private final JobRepository jobRepository;

    public JobService(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    public JobResponse createJob(JobRequest req) {
        Job job = new Job();
        job.setCompanyName(req.getCompanyName());
        job.setRole(req.getRole());
        job.setPackageAmount(req.getPackageAmount());
        job.setLocation(req.getLocation());
        Job saved = jobRepository.save(job);
        return toResponse(saved);
    }

    public List<JobResponse> listJobs() {
        return jobRepository.findAll().stream().map(this::toResponse).collect(Collectors.toList());
    }

    public Job findById(Long id) {
        return jobRepository.findById(id).orElse(null);
    }

    private JobResponse toResponse(Job j) {
        return new JobResponse(j.getId(), j.getCompanyName(), j.getRole(), j.getPackageAmount(), j.getLocation());
    }
}
