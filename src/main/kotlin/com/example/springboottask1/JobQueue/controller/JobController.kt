package com.example.springboottask1.JobQueue.controller

import com.example.springboottask1.JobQueue.viewmodel.Job
import com.example.springboottask1.JobQueue.service.JobService
import org.springframework.web.bind.annotation.*

@RequestMapping("/queue/jobs")
@RestController
class JobController(
    private val jobService: JobService
) {

    @PostMapping
    fun addJob(@RequestBody jobPayload: Job): Job {
        val newJob = jobService.addJob(jobPayload.data, jobPayload.workflowType)
        return newJob
    }

    @PutMapping("/{id}")
    fun updateJob(@PathVariable id: String, @RequestBody jobPayload: Job): Job {
        val updatedJob = jobService.updateJobById(
            id,
            jobPayload.data,
            jobPayload.workflowType,
            jobPayload.status
        )
        return updatedJob
    }

    @GetMapping
    fun getAllJobs(): List<Job>{
        return jobService.getAllJobs()
    }

    @GetMapping("/{id}")
    fun getJobByID(@PathVariable id: String): Job {
        val job = jobService.getJobById(id)
        return job
    }

    @DeleteMapping("/{id}")
    fun deleteJobById(@PathVariable id: String): Job {
        val deletedJob = jobService.deleteJobById(id)
        return deletedJob
    }
}
