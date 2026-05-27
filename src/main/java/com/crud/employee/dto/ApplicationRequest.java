package com.crud.employee.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ApplicationRequest {
    @JsonProperty("studentId")
    private Long studentId;

    @JsonProperty("JobId")
    private Long jobId;
}
