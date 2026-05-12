package com.udemycourse.springboot.lab10.Service;


import com.udemycourse.springboot.lab10.Api.ApiException;
import com.udemycourse.springboot.lab10.Model.JobApplication;
import com.udemycourse.springboot.lab10.Model.JobPost;
import com.udemycourse.springboot.lab10.Model.User;
import com.udemycourse.springboot.lab10.Repository.JobApplicationRepository;
import com.udemycourse.springboot.lab10.Repository.JobPostRepository;
import com.udemycourse.springboot.lab10.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JobApplicationService {

    private final JobApplicationRepository jobApplicationRepository;
    private final UserRepository userRepository;
    private final JobPostRepository jobPostRepository;


    // Get all job applications
    public List<JobApplication> getAllJobApplications() {
        return jobApplicationRepository.findAll();
    }


    // Apply for job
    public void applyForJob(JobApplication jobApplication) {
        User user = userRepository.findUserById(jobApplication.getUserId());
        if (user == null) {
            throw new ApiException("User not found");
        }
        JobPost jobPost = jobPostRepository.findJobPostById(jobApplication.getJobPostId());

        if (jobPost == null) {
            throw new ApiException("Job post not found");
        }
        jobApplicationRepository.save(jobApplication);
    }



    // Withdraw job application
    public void withdrawJobApplication(Integer id) {

        JobApplication jobApplication = jobApplicationRepository.findJobApplicationById(id);

        if (jobApplication == null) {
            throw new ApiException("Job application not found");
        }

        jobApplicationRepository.delete(jobApplication);
    }









}
