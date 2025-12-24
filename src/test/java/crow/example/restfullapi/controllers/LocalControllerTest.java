package crow.example.restfullapi.controllers;

import crow.example.restfullapi.entity.Local;
import crow.example.restfullapi.service.LocalService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(LocalController.class)
class LocalControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private LocalService localService;

    private Local local;

    @BeforeEach
    void setUp() {
        local = Local.builder()
                .id(1L)
                .name("Cinema")
                .floor("Fourth Floor")
                .code("Cin-40-4")
                .build();
    }

    @Test
    public void saveLocal() throws Exception {
        Local postLocal = Local.builder()
                .name("Cinema")
                .floor("Fourth Floor")
                .code("Cin-40-4")
                .build();

        Mockito.when(localService.saveLocal(postLocal)).thenReturn(local);
        mockMvc.perform(post("/saveLocal")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\n" +
                        "   \"name\":\"Cinema\",\n" +
                        "   \"floor\":\"Fourth Floor\",\n"+
                        "   \"code\":\"Cin-40-4\"\n"+
                        "}"))
                .andExpect(status().isOk());

    }

    @Test
    public void findLocalById() throws Exception {
        Mockito.when(localService.findById(1L)).thenReturn(local);
        mockMvc.perform(get("/findLocalById/1")
                        .contentType(MediaType.APPLICATION_JSON))
                        .andExpect(status().isOk())
                        .andExpect(jsonPath("$.name").value(local.getName()));
    }
}