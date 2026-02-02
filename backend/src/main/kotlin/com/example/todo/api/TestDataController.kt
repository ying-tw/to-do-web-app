package com.example.todo.api

import com.example.todo.service.TodoService
import org.springframework.beans.factory.annotation.Value
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/test")
class TestDataController(
    private val service: TodoService,
    @Value("\${app.test-endpoints.enabled:false}")
    private val enabled: Boolean
) {
    @PostMapping("/reset")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun reset() {
        ensureEnabled()
        service.deleteAll()
    }

    private fun ensureEnabled() {
        if (!enabled) throw IllegalStateException("Test endpoints are disabled")
    }
}
