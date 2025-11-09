package com.prescription.service;

import com.prescription.model.Prescription;
import com.prescription.repository.PrescriptionRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class PrescriptionService {
    private final PrescriptionRepository repo;
    public PrescriptionService(PrescriptionRepository repo){this.repo=repo;}
    public Prescription save(Prescription p){return repo.save(p);}
    public List<Prescription> listBetween(LocalDate s, LocalDate e){return repo.findByPrescriptionDateBetween(s,e);}
    public List<Object[]> dayWise(LocalDate s, LocalDate e){return repo.countDayWise(s,e);}
    public void deleteById(Long id){repo.deleteById(id);}
    public Prescription findById(Long id){return repo.findById(id).orElse(null);}
}
