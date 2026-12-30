package at.spengergasse.server.entities;

import at.spengergasse.server.entities.HealthRecord;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;

import java.util.List;

@Entity
public class IllnessRecord extends HealthRecord {
    @OneToMany(mappedBy = "cause")
    @JsonIgnore
    private List<TreatmentRecord> treatments;
    @OneToMany(mappedBy = "cause")
    @JsonIgnore
    private List<MedicationRecord> medications;
    private Integer severity;
    private String symptoms;


    public List<TreatmentRecord> getTreatments() {
        return treatments;
    }

    public void setTreatments(List<TreatmentRecord> treatments) {
        this.treatments = treatments;
    }

    public List<MedicationRecord> getMedications() {
        return medications;
    }

    public void setMedications(List<MedicationRecord> medications) {
        this.medications = medications;
    }

    public Integer getSeverity() {
        return severity;
    }

    public void setSeverity(Integer serverity) {
        this.severity = serverity;
    }

    public String getSymptoms() {
        return symptoms;
    }

    public void setSymptoms(String symptoms) {
        this.symptoms = symptoms;
    }
}
