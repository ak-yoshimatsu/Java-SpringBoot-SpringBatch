package com.example.batch.controller;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.JobParametersInvalidException;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.batch.core.repository.JobExecutionAlreadyRunningException;
import org.springframework.batch.core.repository.JobInstanceAlreadyCompleteException;
import org.springframework.batch.core.repository.JobRestartException;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class OnlineBatchController {

    private final JobLauncher jobLauncher;
    private final Job simpleJob;

    public OnlineBatchController(JobLauncher jobLauncher, Job simpleJob) {
        this.jobLauncher = jobLauncher;
        this.simpleJob = simpleJob;
    }

    @GetMapping("/")
    public String index() {
        System.out.println("ここ");
        return "index";
    }

    @PostMapping("/")
    public String post() {
        return "index";
    }

    @GetMapping("/batch")
    public String batch() throws JobInstanceAlreadyCompleteException, JobExecutionAlreadyRunningException, JobParametersInvalidException, JobRestartException {
        JobExecution exec = jobLauncher.run(simpleJob, new JobParameters());
        return "index";
    }
}
