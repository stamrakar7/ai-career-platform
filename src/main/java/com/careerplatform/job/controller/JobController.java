package com.careerplatform.job.controller;

import com.careerplatform.job.model.Job;
import com.careerplatform.job.model.JobStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/api/jobs")

public class JobController {

    @GetMapping
    public List<Job> getJobs(){

        Job job1 = new Job(
                1L,
                "Senior Software Engineer",
                "Example Technology",
                "Raleigh, NC",
                "Develop enterprise applications",
                JobStatus.SAVED
        );

        Job job2 = new Job(
                2L,
                "Engineering Manager",
                "Example Software",
                "Remote",
                "Lead a software engineering team",
                JobStatus.APPLIED
        );

        return List.of(job1, job2);



    }
}
