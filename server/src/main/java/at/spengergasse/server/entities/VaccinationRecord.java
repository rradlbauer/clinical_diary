package at.spengergasse.server.entities;

import at.spengergasse.server.entities.HealthRecord;
import jakarta.persistence.Entity;

@Entity
public class VaccinationRecord extends HealthRecord {
    private String vaccineName;
    private String batch;
    private String vaccinatedBy;

    public String getVaccineName() {
        return vaccineName;
    }

    public void setVaccineName(String vaccineName) {
        this.vaccineName = vaccineName;
    }

    public String getBatch() {
        return batch;
    }

    public void setBatch(String batch) {
        this.batch = batch;
    }

    public String getVaccinatedBy() {
        return vaccinatedBy;
    }

    public void setVaccinatedBy(String vaccinatedBy) {
        this.vaccinatedBy = vaccinatedBy;
    }
}
