package backend;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

@Entity 
@Table(name = "applications")
public class InternshipApplication {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String company;
    private String status;

    public InternshipApplication(String company, String status) {
        this.company = company;
        this.status = status;
    }

    protected InternshipApplication(){

    }

    public String getCompany() {
        return company;
    }

    public void setStatus(String newStatus) {
        this.status = newStatus;
    }

    public String getStatus() {
        return status;
    }

    public Integer getId() {
    return id;
}
}