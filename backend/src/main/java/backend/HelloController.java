package backend;
import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.bind.annotation.*;

@RestController
public class HelloController {

    private final ApplicationRepository applicationRepository;

    public HelloController(ApplicationRepository applicationRepository){
        this.applicationRepository = applicationRepository;

    }
    @GetMapping("/hello")
    public String greet() {
        return "Hello from Internship tracker";
    }

    @GetMapping("/applications")
    public List<InternshipApplication> getApplications() {
        return applicationRepository.findAll(
            Sort.by("id")
        );
        
    }

    @GetMapping("/applications/{id}")
    public InternshipApplication getApplication(
        @PathVariable Integer id) {
              return applicationRepository.findById(id)
        .orElseThrow(() -> new ResponseStatusException(
            HttpStatus.NOT_FOUND,
            "Application not found"
        
        )
);
            
        }

    private void validateStatus(String status) {
        if (!"Applied".equals(status)
                && !"Interview".equals(status)
                && !"Rejected".equals(status)
                && !"Offer".equals(status)) {
                    throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid application status"
                    );
                }
    }
    
    @PostMapping("/applications") 
    public InternshipApplication addApplication(
        @RequestBody InternshipApplication application) {

            String status = application.getStatus();

            validateStatus(status);
            
            return applicationRepository.save(application);
        }
    
    @PutMapping("/applications/{id}")
    public InternshipApplication updateApplication(
        @PathVariable Integer id,
        @RequestBody InternshipApplication update) {

            InternshipApplication existing = applicationRepository.findById(id).orElseThrow(() ->
            new ResponseStatusException(
                HttpStatus.NOT_FOUND, 
                "Application not found"
            ));

            String newStatus = update.getStatus();

            validateStatus(newStatus);

            existing.setStatus(newStatus);
            return applicationRepository.save(existing);
        }

    @DeleteMapping("/applications/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteApplication(@PathVariable Integer id) {
        InternshipApplication existing = applicationRepository.findById(id).orElseThrow(() -> 
        new ResponseStatusException(HttpStatus.NOT_FOUND, "Application not found"));
        applicationRepository.delete(existing);
        }
        
    
}
