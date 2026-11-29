package com.springboot.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(properties = {
        "spring.security.user.name=test-user",
        "spring.security.user.password=test-password"
})
@AutoConfigureMockMvc
class HomeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void homePageRedirectsToLoginWhenSignedOut() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isFound())
                .andExpect(redirectedUrl("http://localhost/login"));
    }

    @Test
    void successfulLoginRedirectsToHomeWhenAnotherUrlWasRequested() throws Exception {
        MockHttpSession session = new MockHttpSession();
        mockMvc.perform(get("/account").session(session))
                .andExpect(redirectedUrl("http://localhost/login"));

        CsrfToken csrfToken = (CsrfToken) mockMvc.perform(get("/login").session(session))
                .andReturn().getRequest().getAttribute(CsrfToken.class.getName());

        mockMvc.perform(post("/login").session(session)
                        .param("username", "test-user")
                        .param("password", "test-password")
                        .param(csrfToken.getParameterName(), csrfToken.getToken()))
                .andExpect(status().isFound())
                .andExpect(redirectedUrl("/"));
    }
}
