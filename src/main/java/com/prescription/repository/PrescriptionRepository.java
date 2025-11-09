package com.prescription.repository;

import com.prescription.model.Prescription;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.time.LocalDate;
import java.util.List;

public interface PrescriptionRepository extends JpaRepository<Prescription, Long> {

    List<Prescription> findByPrescriptionDateBetween(LocalDate start, LocalDate end);

    @Query("SELECT CAST(p.prescriptionDate AS date) as d, COUNT(p) FROM Prescription p WHERE p.prescriptionDate BETWEEN :start AND :end GROUP BY CAST(p.prescriptionDate AS date)")
    List<Object[]> countDayWise(LocalDate start, LocalDate end);
}
