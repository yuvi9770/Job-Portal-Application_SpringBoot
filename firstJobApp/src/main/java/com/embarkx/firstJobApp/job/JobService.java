package com.embarkx.firstJobApp.job;

import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class JobService {
//    private List<Job> jobs = new ArrayList<>();
    JobRepository jobRepository;
    private long nextId = 1L;

    public JobService(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    // Get/job
    public List<Job> findAll() {
        return jobRepository.findAll();
    }

    // post/job
    public void createJob(Job j) {
//        j.setId(nextId++);
        jobRepository.save(j);
    }

    // Get/job/{id}
    public Job getJobById(Long id) {
        return jobRepository.findById(id).orElse(null);
    }

    // delete/job/{id}
    public boolean deleteJobById(Long id) {
        try {
            jobRepository.deleteById(id);
            return true;
        }catch (Exception e) {
            return false;
        }
    }

    // Put/jobs/{id}
    public boolean updateJobById(Long id, Job j) {
        Optional<Job> jobOptional = jobRepository.findById(id);
        if(jobOptional.isPresent()){
            Job jd = jobOptional.get();
            jd.setTitle(j.getTitle());
            jd.setDescription(j.getDescription());
            jd.setMinSalary(j.getMinSalary());
            jd.setMaxSalary(j.getMaxSalary());
            jd.setLocation(j.getLocation());
            jobRepository.save(jd);
            return true;
        }
        return false;
    }
}