package at.spengergasse.server.entities;

import at.spengergasse.server.entities.HealthRecord;
import at.spengergasse.server.entities.IllnessRecord;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class MedicationRecord extends HealthRecord {
    @ManyToOne
    @JoinColumn(name="illness_id")
    private IllnessRecord cause;
    private String dosage;
    private String prescribedBy;

    public IllnessRecord getCause() {
        return cause;
    }

    public void setCause(IllnessRecord cause) {
        this.cause = cause;
    }

    public String getDosage() {
        return dosage;
    }

    public void setDosage(String dosage) {
        this.dosage = dosage;
    }

    public String getPrescribedBy() {
        return prescribedBy;
    }

    public void setPrescribedBy(String prescribedBy) {
        this.prescribedBy = prescribedBy;
    }
}
