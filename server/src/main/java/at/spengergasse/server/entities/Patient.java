package at.spengergasse.server.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "patients")
public class Patient extends User {
    private Long ssn;
    private LocalDate birth;


    @ManyToMany
    @JsonIgnore
    private List<Doctor> doctors;
    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "pat_id")
    @JsonIgnore
    private List<HealthRecord> records;

    public Long getSsn() {
        return ssn;
    }

    public void setSsn(Long svnr) {
        this.ssn = svnr;
    }

    public List<Doctor> getDoctors() {
        return doctors;
    }

    public void setDoctors(List<Doctor> doctors) {
        this.doctors = doctors;
    }

    public List<HealthRecord> getRecords() {
        return records;
    }

    public void setRecords(List<HealthRecord> records) {
        this.records = records;
    }

    public LocalDate getBirth() {
        return birth;
    }

    public void setBirth(LocalDate birth) {
        this.birth = birth;
    }
}
