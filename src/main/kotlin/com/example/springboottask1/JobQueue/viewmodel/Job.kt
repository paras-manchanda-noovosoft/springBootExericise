package com.example.springboottask1.JobQueue.viewmodel
import java.time.LocalDateTime
import java.util.UUID

enum class WorkflowType {
    EMAIL
}

enum class JobStatus {
    PENDING,
    COMPLETED
}

data class Job(
    val id: String = UUID.randomUUID().toString(),
    val workflowType: WorkflowType = WorkflowType.EMAIL,
    val data: String,
    val status: JobStatus = JobStatus.PENDING,
    val createdAt: LocalDateTime = LocalDateTime.now()
)