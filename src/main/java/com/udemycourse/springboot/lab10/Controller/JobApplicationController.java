package com.udemycourse.springboot.lab10.Controller;


import com.udemycourse.springboot.lab10.Api.ApiResponse;
import com.udemycourse.springboot.lab10.Model.JobApplication;
import com.udemycourse.springboot.lab10.Service.JobApplicationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/job-application")
@RequiredArgsConstructor
public class JobApplicationController {
    private final JobApplicationService jobApplicationService;

    // Get
    @GetMapping("/get")
    public ResponseEntity<?> getAllJobApplications() {
        return ResponseEntity.status(200)
                .body(jobApplicationService.getAllJobApplications());
    }

    // Apply
    @PostMapping("/apply")
    public ResponseEntity<?> applyForJob(@RequestBody @Valid JobApplication jobApplication, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }

        jobApplicationService.applyForJob(jobApplication);
        return ResponseEntity.status(200).body(new ApiResponse("Job application submitted successfully"));
    }


    //Withdraw
    @DeleteMapping("/withdraw/{id}")
    public ResponseEntity<?> withdrawJobApplication(@PathVariable Integer id) {
        jobApplicationService.withdrawJobApplication(id);
        return ResponseEntity.status(200).body(new ApiResponse("Job application withdrawn successfully"));
    }



}
