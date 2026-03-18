package com.dcj.JobApp.repo;

import com.dcj.JobApp.model.JobPost;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaJobRepo extends JpaRepository<JobPost, Integer> {
}
