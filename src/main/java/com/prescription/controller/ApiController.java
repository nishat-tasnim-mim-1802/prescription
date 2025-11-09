package com.prescription.controller;

import com.prescription.model.Prescription;
import com.prescription.repository.PrescriptionRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/prescription")
public class ApiController {
    private final PrescriptionRepository repo;
    public ApiController(PrescriptionRepository repo){this.repo = repo;}

    @GetMapping
    public List<Prescription> all(){ return repo.findAll(); }
}

