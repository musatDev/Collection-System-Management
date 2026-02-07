package entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "appraisals")
public class Appraisal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double price;

    private LocalDateTime appraisalDate;

    private String expertName;

    @ManyToOne
    @JoinColumn(name = "artifact_id")
    private Artifact artifact;

    public Appraisal() {}

    public Appraisal(double price, LocalDateTime appraisalDate, String expertName) {
        this.price = price;
        this.appraisalDate = appraisalDate;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public LocalDateTime getAppraisalDate() {
        return appraisalDate;
    }

    public void setAppraisalDate(LocalDateTime appraisalDate) {
        this.appraisalDate = appraisalDate;
    }

    public String getExpertName() {
        return expertName;
    }

    public void setExpertName(String expertName) {
        this.expertName = expertName;
    }

    public Artifact getArtifact() {
        return artifact;
    }

    public void setArtifact(Artifact artifact) {
        this.artifact = artifact;
    }
}
