package com.crud.employee.repository;

import com.crud.employee.model.ApplicationEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ApplicationRepository extends JpaRepository<ApplicationEntity, Long> {
    boolean existsByStudentIdAndJobId(Long studentId, Long jobId);
}
