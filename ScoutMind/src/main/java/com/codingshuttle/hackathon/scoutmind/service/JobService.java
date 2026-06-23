package com.codingshuttle.hackathon.scoutmind.service;

import com.codingshuttle.hackathon.scoutmind.entity.Job;
import com.codingshuttle.hackathon.scoutmind.entity.User;
import com.codingshuttle.hackathon.scoutmind.enums.EmploymentType;
import com.codingshuttle.hackathon.scoutmind.enums.JobType;

import java.math.BigDecimal;
import java.util.List;

public interface JobService {
        Job createJob(Job job);

        Job getJob(Long id);

        List<Job> getAllJobs();

        List<Job> getJobsByRecruiter(User recruiter);

        Job updateJob(Long id, Job updatedDetails);

        void deleteJob(Long id);

        List<Job> searchJobs(String query);

        List<Job> filterJobs(JobType jobType, EmploymentType employmentType, String location,
                        BigDecimal minSalary, BigDecimal maxSalary, String skill);
}
