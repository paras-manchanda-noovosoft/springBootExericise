package com.example.springboottask1.JobQueue.service

import com.example.springboottask1.JobQueue.viewmodel.Job
import com.example.springboottask1.JobQueue.viewmodel.JobStatus
import com.example.springboottask1.JobQueue.viewmodel.WorkflowType
import com.example.springboottask1.exception.JobAlreadyProcessedException
import com.example.springboottask1.exception.JobNotFoundException
import org.springframework.stereotype.Service

@Service
class JobService {

    private val allJobs = HashMap<String, Job>()

    fun addJob(data: String, workflowType: WorkflowType): Job {
        val job = Job(data = data, workflowType = workflowType)
        allJobs += job.id to job;
        return job;
    }

    fun updateJobById(
        jobId: String,
        data: String,
        workflowType: WorkflowType,
        status: JobStatus = JobStatus.PENDING
    ): Job {
        val job = allJobs[jobId] ?: throw JobNotFoundException("Job ID $jobId is not exists");

        if (job.status == JobStatus.COMPLETED) {
            throw JobAlreadyProcessedException("Job ID $jobId has already been processed.")
        }

        val updatedJob = job.copy(data = data, workflowType = workflowType, status = status)
        allJobs[job.id] = updatedJob
        return updatedJob
    }

    fun getJobById(jobId: String): Job {
        return allJobs[jobId] ?: throw JobNotFoundException("Job ID $jobId is not exists");
    }

    fun getAllJobs(): List<Job> {
        return allJobs.values.toList();
    }

    fun deleteJobById(jobId: String): Job {
        val job= allJobs[jobId] ?: throw JobNotFoundException("Job ID $jobId is not exists");

        if (job.status == JobStatus.COMPLETED) {
            throw JobAlreadyProcessedException("Job ID $jobId has already been processed, can't be deleted")
        }

        allJobs.remove(jobId)
        return job
    }
}