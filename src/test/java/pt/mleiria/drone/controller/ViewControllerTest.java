package pt.mleiria.drone.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@WebMvcTest(ViewController.class)
class ViewControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void botView_ReturnsBotTemplate() throws Exception {
        mockMvc.perform(get("/bot-view"))
                .andExpect(status().isOk())
                .andExpect(view().name("bot"));
    }

    @Test
    void coordinatesView_ReturnsCoordinatesTemplate() throws Exception {
        mockMvc.perform(get("/coordinates-view"))
                .andExpect(status().isOk())
                .andExpect(view().name("coordinates"));
    }
}
