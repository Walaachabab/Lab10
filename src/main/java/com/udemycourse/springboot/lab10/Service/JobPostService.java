package com.udemycourse.springboot.lab10.Service;


import com.udemycourse.springboot.lab10.Api.ApiException;
import com.udemycourse.springboot.lab10.Model.JobPost;
import com.udemycourse.springboot.lab10.Repository.JobPostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JobPostService {
    private final JobPostRepository jobPostRepository;

    // Get all job posts
    public List<JobPost> getAllJobPosts(){
        return jobPostRepository.findAll();
    }

    // Add job post
    public void addJobPost(JobPost jobPost) {
        jobPostRepository.save(jobPost);
    }

    // Update job post
    public void updateJobPost(Integer id, JobPost jobPost) {

        JobPost oldJobPost = jobPostRepository.findJobPostById(id);

        if (oldJobPost == null) {
            throw new ApiException("Job post not found");
        }

        oldJobPost.setTitle(jobPost.getTitle());
        oldJobPost.setDescription(jobPost.getDescription());
        oldJobPost.setLocation(jobPost.getLocation());
        oldJobPost.setSalary(jobPost.getSalary());
        oldJobPost.setPostingDate(jobPost.getPostingDate());

        jobPostRepository.save(oldJobPost);
    }



    // Delete job post
    public void deleteJobPost(Integer id) {
        JobPost jobPost = jobPostRepository.findJobPostById(id);
        if (jobPost == null) {
            throw new ApiException("Job post not found");
        }
        jobPostRepository.delete(jobPost);
    }


}
