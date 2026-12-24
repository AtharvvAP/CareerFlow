
package com.atharva.jobtrack;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import org.springframework.http.MediaType;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;

@SpringBootTest
@AutoConfigureMockMvc
class JobTrackApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void contextLoads() {
    }

    @Test
    void getAllApplicationsShouldReturnSuccess() throws Exception {

        mockMvc.perform(get("/api/applications"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray());
    }

    @Test
    void addApplicationShouldReturnSuccess() throws Exception {

        mockMvc.perform(post("/api/applications")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                    {
                        "company": "Google",
                        "role": "Java Developer",
                        "status": "Applied",
                        "date": "2026-12-22"
                    }
                    """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.company").value("Google"))
                .andExpect(jsonPath("$.role").value("Java Developer"))
                .andExpect(jsonPath("$.status").value("Applied"));
    }

    @Test
    void addApplicationWithEmptyCompanyShouldReturnBadRequest() throws Exception {

        mockMvc.perform(post("/api/applications")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                    {
                        "company": "",
                        "role": "Java Developer",
                        "status": "Applied",
                        "date": "2026-12-22"
                    }
                    """))
                .andExpect(status().isBadRequest());
    }

    @Test
    void updateApplicationShouldReturnUpdatedApplication() throws Exception {

        mockMvc.perform(put("/api/applications/5")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                    {
                        "company": "Google",
                        "role": "Java Developer",
                        "status": "Interview",
                        "date": "2026-12-23"
                    }
                    """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.company").value("Google"))
                .andExpect(jsonPath("$.status").value("Interview"));
    }

    @Test
    void updateApplicationWithInvalidIdShouldReturnNotFound() throws Exception {

        mockMvc.perform(put("/api/applications/999999")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                    {
                        "company": "Google",
                        "role": "Java Developer",
                        "status": "Interview",
                        "date": "2026-12-24"
                    }
                    """))
                .andExpect(status().isNotFound());
    }
}
