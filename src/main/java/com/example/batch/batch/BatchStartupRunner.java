package com.example.batch.batch;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class BatchStartupRunner implements CommandLineRunner {

    private final JobLauncher jobLauncher;
    private final Job simpleJob;


    public BatchStartupRunner(JobLauncher jobLauncher, Job simpleJob){
        this.jobLauncher = jobLauncher;
        this.simpleJob = simpleJob;
    }

    @Override
    public void run(String... args) throws Exception {

        JobExecution exec = jobLauncher.run(simpleJob, new JobParameters());

        System.out.println("バッチ処理実行: " + exec.getStatus());
    }
}
