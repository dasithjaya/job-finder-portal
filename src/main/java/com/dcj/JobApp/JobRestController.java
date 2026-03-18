package com.dcj.JobApp;

import com.dcj.JobApp.model.JobPost;
import com.dcj.JobApp.service.JobService;
import com.dcj.JobApp.service.JpaJobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// If you use @Controler annotation then it should return a JSP
// But when using REST APIs we do not want JSP. We only need a JSON data out put
// For this we can add @ResponseBody annotation on top of methods
// @Controller

// Other than instead of using @Controller annotation we can use @RestController annotation
// Then code knows this returns a JSON data instead of JSP
@RestController
// @CrossOrigin annotation is used to give access to connect with the front end run on giver URL
@CrossOrigin(origins = "http://localhost:3000/")
public class JobRestController {
    @Autowired
    private JpaJobService service;

    @GetMapping("job-posts")
//    @ResponseBody
    public List<JobPost> getAllJobs() {
        return service.getAllJobs();
    }

    // If we set produce as "application/json" then REST API only supports JSON format as output.
    // It not support any other types as XML
    // It will return 406 "Not Acceptable" error
    @GetMapping(path = "job-post/{postId}", produces = {"application/json"})
    public JobPost getJob(@PathVariable("postId") int postId) {
        return service.getJob(postId);
    }

    @GetMapping("job-posts/keyword/{keyword}")
    public List<JobPost> searchByKeyword(@PathVariable("keyword") String keyword) {
        return service.searchByKeyword(keyword);
    }

    // Also as above "produces", for the POST requests we can define an acceptable type using "consumes"
    // Otherwise server will return 415 "Unsupported Media Type" error
    @PostMapping(path = "job-post", consumes = {"application/json"})
    public JobPost addJob(@RequestBody JobPost jobPost) {
        service.addJob(jobPost);
        return service.getJob(jobPost.getPostId());
    }

    @PutMapping("job-post")
    public JobPost updateJob(@RequestBody JobPost jobPost) {
        return service.updateJob(jobPost);
    }

    @DeleteMapping("job-post/{postId}")
    public void deleteJob(@PathVariable("postId") int postId) {
        service.deleteJob(postId);
    }

    @GetMapping("load")
    public String loadData() {
        service.loadData();
        return "Success";
    }
}
