package com.prescription.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Entity
public class Prescription {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    private LocalDate prescriptionDate;

    @NotBlank
    private String patientName;

    @Min(0) @Max(120)
    private Integer patientAge;

    @NotBlank
    private String gender;

    @Lob
    private String diagnosis;

    @Lob
    private String medicines;

    private LocalDate nextVisitDate;

    // getters / setters
    public Long getId(){return id;}
    public void setId(Long id){this.id = id;}
    public LocalDate getPrescriptionDate(){return prescriptionDate;}
    public void setPrescriptionDate(LocalDate prescriptionDate){this.prescriptionDate = prescriptionDate;}
    public String getPatientName(){return patientName;}
    public void setPatientName(String patientName){this.patientName = patientName;}
    public Integer getPatientAge(){return patientAge;}
    public void setPatientAge(Integer patientAge){this.patientAge = patientAge;}
    public String getGender(){return gender;}
    public void setGender(String gender){this.gender = gender;}
    public String getDiagnosis(){return diagnosis;}
    public void setDiagnosis(String diagnosis){this.diagnosis = diagnosis;}
    public String getMedicines(){return medicines;}
    public void setMedicines(String medicines){this.medicines = medicines;}
    public LocalDate getNextVisitDate(){return nextVisitDate;}
    public void setNextVisitDate(LocalDate nextVisitDate){this.nextVisitDate = nextVisitDate;}

}
