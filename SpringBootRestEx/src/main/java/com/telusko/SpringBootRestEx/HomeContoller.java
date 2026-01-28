package com.telusko.SpringBootRestEx;

import com.telusko.SpringBootRestEx.model.JobPost;
import com.telusko.SpringBootRestEx.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
public class HomeContoller {

    @Autowired
    private JobService jr;

    @GetMapping("jobPosts")
//    @ResponseBody //used without RestController
    public List<JobPost> allData(){
        return jr.getAllJobs();
    }

    @GetMapping("jobPost/{postId}") //"jobPost/{postId}" postId is the value coming from the url
    public JobPost getJob(@PathVariable int postId){ //PathVariable is there to accept values from url eg. localhost:8080/jobpost/2 2 is accepted by path variable
        return jr.getJob(postId );
    }

    @PostMapping("addJob")
    public JobPost addJob(@RequestBody JobPost jp){ //RequestBody is used to accept the value(json) from the user
        jr.add(jp);
        return jr.getJob(jp.getPostId());
    }

    @PutMapping("jobPost")
    public JobPost update(@RequestBody JobPost jp){
        jr.updateJob(jp);
        return jr.getJob(jp.getPostId());
    }

    @DeleteMapping("jobPost/{postId}")
    public String delete(@PathVariable int postId){
        jr.delete(postId);
        return "Deleted";
    }

    @GetMapping("jobPosts/keyword/{keyword}")
    public List<JobPost> searchByKeyword(@PathVariable("keyword") String keyword){
        return jr.search(keyword);
    }

    @GetMapping("load")
    public String load(){
        jr.load();
        return "Success";
    }
}
