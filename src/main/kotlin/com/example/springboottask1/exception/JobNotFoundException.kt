package com.example.springboottask1.exception

import java.lang.RuntimeException

class JobNotFoundException(message: String) : RuntimeException(message)