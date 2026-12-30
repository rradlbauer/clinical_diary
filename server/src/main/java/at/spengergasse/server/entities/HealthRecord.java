package at.spengergasse.server.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;

@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,          // we use a name (String) for distinguishing
        include = JsonTypeInfo.As.PROPERTY,  // The type field is a property in the JSON object
        property = "type"                    // name of the field in JSON (can be named as you like, e.g., "type" or "@class")
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = IllnessRecord.class, name = "illness"),
        @JsonSubTypes.Type(value = MedicationRecord.class, name = "medication"),
        @JsonSubTypes.Type(value = TreatmentRecord.class, name = "treatment"),
        @JsonSubTypes.Type(value = VaccinationRecord.class, name = "vaccination"),
})
@Entity
@Inheritance(strategy = InheritanceType.JOINED)
public class HealthRecord {
    @Id
    @GeneratedValue(strategy =  GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String description;
    @Column(name="hr_begin")
    private LocalDate begin;
    @Column(name="hr_end")
    private LocalDate end;
    @Column(name="hr_comments")
    private String comments;
    @OneToMany
    @JoinColumn(name = "hr_id")
    private List<Attachment> attachments;
    @OneToOne
    private RecordConfirmation confirmation;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getBegin() {
        return begin;
    }

    public void setBegin(LocalDate begin) {
        this.begin = begin;
    }

    public LocalDate getEnd() {
        return end;
    }

    public void setEnd(LocalDate end) {
        this.end = end;
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    @JsonIgnore
    public List<Attachment> getAttachments() {
        return attachments;
    }

    public void setAttachments(List<Attachment> attachments) {
        this.attachments = attachments;
    }

    public RecordConfirmation getConfirmation() {
        return confirmation;
    }

    public void setConfirmation(RecordConfirmation confirmation) {
        this.confirmation = confirmation;
    }
}
