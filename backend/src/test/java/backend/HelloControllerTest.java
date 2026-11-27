package backend;
import static org.hamcrest.Matchers.isOneOf;
import java.util.Optional;
import org.springframework.http.MediaType;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(HelloController.class)
class HelloControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ApplicationRepository applicationRepository;

    @Test
    void shouldReturn404WhenApplicationDoesNotExist() throws Exception {

        when(applicationRepository.findById(999999))
            .thenReturn(Optional.empty());

        mockMvc.perform(get("/applications/999999"))
            .andExpect(status().isNotFound());
    }

    @Test 
    void shouldReturn200WhenApplicationExists() throws Exception {
        InternshipApplication microsoft = new InternshipApplication("Microsoft", "Offer");

        when(applicationRepository.findById(2)).thenReturn(Optional.of(microsoft));

        mockMvc.perform(get("/applications/2"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.company").value("Microsoft"))
        .andExpect(jsonPath("$.status").value("Offer"));
        
    }

    @Test 
    void shouldRejectInvalidApplicationStatus() throws Exception {
        mockMvc.perform(post("/applications")
        .contentType(MediaType.APPLICATION_JSON)
        .content("""
            {
                "company": "TestInvalid",
                "status": "Anything"
            }
            """))
    .andExpect(status().isBadRequest());
    
    }
}