package org.example.prudwiceo_job_portal_using_spring_mvc.controller;

import org.example.prudwiceo_job_portal_using_spring_mvc.Model.JobPost;
import org.example.prudwiceo_job_portal_using_spring_mvc.Service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class jobController {

    @Autowired
    private JobService jobService;

    @GetMapping({"/","home"})
    public String home()
    {
        return "home";
    }

    @GetMapping("addjob")
    public String addjob()
    {
        return "addjob";
    }

    @PostMapping("handleForm")
    public String handleForm(JobPost jobPost)
    {
        return "success";
    }

    @GetMapping("viewalljobs")
    public String viewAllJobs(Model mv)
    {
        List<JobPost>jobPostList=jobService.getAll();

        mv.addAttribute("jobPosts",jobPostList);

        return "viewalljobs";
    }
}
