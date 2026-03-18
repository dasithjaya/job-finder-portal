package com.dcj.JobApp.service;

import com.dcj.JobApp.model.JobPost;
import com.dcj.JobApp.repo.JobRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

//@Service
public class JobService {
    @Autowired
    private JobRepo repo;

    public void addJob(JobPost jobPost) {
        repo.addJob(jobPost);
    }

    public List<JobPost> getAllJobs() {
        return repo.getAllJobs();
    }

    public JobPost getJob(int postId) {
        return repo.getJob(postId);
    }

    public JobPost updateJob(JobPost jobPost) {
        return repo.updateJob(jobPost);
    }

    public String deleteJob(int postId) {
        return repo.deleteJob(postId);
    }
}
