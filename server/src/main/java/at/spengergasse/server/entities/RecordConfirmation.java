package at.spengergasse.server.entities;

import at.spengergasse.server.entities.Doctor;
import at.spengergasse.server.entities.HealthRecord;
import at.spengergasse.server.entities.IcdCode;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class RecordConfirmation {
    @Id
    @GeneratedValue(strategy =  GenerationType.IDENTITY)
    private Long id;
    private LocalDateTime confirmedAt;
    private String comment;
    @OneToOne
    @JsonIgnore
    private HealthRecord record;
    @ManyToOne
    @JoinColumn(name="doc_id")
    private Doctor doctor;
    @ManyToOne
    @JoinColumn(name="icd_id")
    private IcdCode code;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getConfirmedAt() {
        return confirmedAt;
    }

    public void setConfirmedAt(LocalDateTime confirmedAt) {
        this.confirmedAt = confirmedAt;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public HealthRecord getRecord() {
        return record;
    }

    public void setRecord(HealthRecord record) {
        this.record = record;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public void setDoctor(Doctor doctor) {
        this.doctor = doctor;
    }

    public IcdCode getCode() {
        return code;
    }

    public void setCode(IcdCode code) {
        this.code = code;
    }
}
