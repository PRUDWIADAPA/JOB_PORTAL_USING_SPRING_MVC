package org.example.prudwiceo_job_portal_using_spring_mvc.Service;

import org.example.prudwiceo_job_portal_using_spring_mvc.Model.JobPost;
import org.example.prudwiceo_job_portal_using_spring_mvc.Repo.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobService {

    @Autowired
    private JobRepository jobRepository;
    public void addJob(JobPost jobPost)
    {
    jobRepository.addjob(jobPost);
    }

    public List<JobPost>getAll()
    {
        return jobRepository.jobPostList();
    }
}
