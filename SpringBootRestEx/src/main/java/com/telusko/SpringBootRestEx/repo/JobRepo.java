package com.telusko.SpringBootRestEx.repo;

import com.telusko.SpringBootRestEx.model.JobPost;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JobRepo extends JpaRepository<JobPost,Integer> {

    List<JobPost> findByPostProfileContainingOrPostDescContaining(String postProfile,String postDesc);

}

//Use this in case of no JPA
//    List<JobPost> jobs = new ArrayList<>(Arrays.asList(
//
//            new JobPost(1, "Java Developer", "Must have good experience in core Java and advanced Java", 2,
//                    List.of("Core Java", "J2EE", "Spring Boot", "Hibernate")),
//
//
//            new JobPost(2, "Frontend Developer", "Experience in building responsive web applications using React", 3,
//                    List.of("HTML", "CSS", "JavaScript", "React")),
//
//
//            new JobPost(3, "Data Scientist", "Strong background in machine learning and data analysis", 4,
//                    List.of("Python", "Machine Learning", "Data Analysis")),
//
//
//            new JobPost(4, "Network Engineer", "Design and implement computer networks for efficient data communication", 5,
//                    List.of("Networking", "Cisco", "Routing", "Switching")),
//
//
//            new JobPost(5, "Mobile App Developer", "Experience in mobile app development for iOS and Android", 3,
//                    List.of("iOS Development", "Android Development", "Mobile App"))
//    ));
//
//    public List<JobPost> allJobs(){
//        return jobs;
//    }
//
//    public void addJob(JobPost j){
//        jobs.add(j);
//    }
//
//    public JobPost getJob(int postId){
//
//        for(JobPost job : jobs){
//            if(job.getPostId() == postId)
//                return job;
//        }
//
//        return null;
//    }
//
//    public void updateJob(JobPost jp) {
//        for(JobPost job : jobs){
//            if(job.getPostId() == jp.getPostId()){
//                job.setPostProfile(jp.getPostProfile());
//                job.setPostDesc(jp.getPostDesc());
//                job.setReqExperience(jp.getReqExperience());
//                job.setPostTechStack(jp.getPostTechStack());
//            }
//        }
//    }
//
//    public void delete(int postId) {
//        for(JobPost job : jobs){
//            if(job.getPostId() == postId)
//                jobs.remove(job);
//        }
//    }
