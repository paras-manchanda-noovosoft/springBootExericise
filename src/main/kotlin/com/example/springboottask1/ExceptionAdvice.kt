package com.example.springboottask1

import com.example.springboottask1.exception.JobAlreadyProcessedException
import com.example.springboottask1.exception.JobNotFoundException
import jakarta.servlet.http.HttpServletResponse
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.ControllerAdvice
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler


@ControllerAdvice
class ExceptionAdvice : ResponseEntityExceptionHandler() {

    @ExceptionHandler(JobNotFoundException::class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    fun customHandleNotFoundException(exception: JobNotFoundException,response: HttpServletResponse) {
        response.sendError(HttpStatus.NOT_FOUND.value(), exception.message)
    }

    @ExceptionHandler(JobAlreadyProcessedException::class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    fun customHandleBadRequestException(exception: JobAlreadyProcessedException,response: HttpServletResponse) {
        response.sendError(HttpStatus.BAD_REQUEST.value(), exception.message)
    }
}