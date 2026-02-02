package com.example.todo.api

import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.http.MediaType
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.get
import org.springframework.test.web.servlet.post

@SpringBootTest(properties = ["spring.profiles.active=test"])
@AutoConfigureMockMvc
class TodoControllerTest(
    @Autowired private val mvc: MockMvc
) {

    @Test
    fun `list returns array`() {
        mvc.get("/api/todos")
            .andExpect {
                status { isOk() }
                content { contentTypeCompatibleWith(MediaType.APPLICATION_JSON) }
                jsonPath("$").isArray
            }
    }

    @Test
    fun `create returns created todo`() {
        mvc.post("/api/todos") {
            contentType = MediaType.APPLICATION_JSON
            content = """{\"title\":\"hello\"}"""
        }.andExpect {
            status { isCreated() }
            jsonPath("$.title") { value("hello") }
            jsonPath("$.completed") { value(false) }
        }
    }
}
