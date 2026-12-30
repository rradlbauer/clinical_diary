package at.spengergasse.server.entities;

import at.spengergasse.server.entities.HealthRecord;
import at.spengergasse.server.entities.IllnessRecord;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class TreatmentRecord extends HealthRecord {
    @ManyToOne
    @JoinColumn(name="illness_id")
    private IllnessRecord cause;
    private String treatmentType;
    private String performedBy;

    public IllnessRecord getCause() {
        return cause;
    }

    public void setCause(IllnessRecord cause) {
        this.cause = cause;
    }

    public String getTreatmentType() {
        return treatmentType;
    }

    public void setTreatmentType(String treatmentType) {
        this.treatmentType = treatmentType;
    }

    public String getPerformedBy() {
        return performedBy;
    }

    public void setPerformedBy(String performedBy) {
        this.performedBy = performedBy;
    }
}
