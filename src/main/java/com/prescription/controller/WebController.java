package com.prescription.controller;


import com.prescription.model.Prescription;
import com.prescription.service.PrescriptionService;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;

@Controller
public class WebController {

    private final PrescriptionService service;

    public WebController(PrescriptionService service) {
        this.service = service;
    }

    @GetMapping("/login")
    public String login() {
        return "login";

    }

    @GetMapping({"/", "/prescriptions"})
    public String list(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to,
            Model model) {

        YearMonth ym = YearMonth.now();
        LocalDate defaultFrom = ym.atDay(1);
        LocalDate defaultTo = ym.atEndOfMonth();

        if (from == null) from = defaultFrom;
        if (to == null) to = defaultTo;

        List<Prescription> list = service.listBetween(from, to);
        model.addAttribute("prescriptions", list);
        model.addAttribute("from", from);
        model.addAttribute("to", to);
        return "list";
    }

    @GetMapping("/prescriptions/new")
    public String createForm(Model model) {
        model.addAttribute("prescription", new Prescription());
        return "form";
    }

    @GetMapping("/prescriptions/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("prescription", service.findById(id));
        return "form";
    }

    @PostMapping("/prescriptions/save")
    public String save(@Valid @ModelAttribute Prescription prescription, BindingResult br, Model model) {
        if (br.hasErrors()) {
            return "form";
        }
        service.save(prescription);
        return "redirect:/prescriptions";
    }

    @PostMapping("/prescriptions/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.deleteById(id);
        return "redirect:/prescriptions";
    }

    @GetMapping("/report")
    public String report(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to,
            Model model) {

        YearMonth ym = YearMonth.now();
        LocalDate defaultFrom = ym.atDay(1);
        LocalDate defaultTo = ym.atEndOfMonth();
        if (from == null) from = defaultFrom;
        if (to == null) to = defaultTo;

        var rows = service.dayWise(from, to);
        model.addAttribute("rows", rows);
        model.addAttribute("from", from);
        model.addAttribute("to", to);
        return "report";
    }

    @GetMapping("/rxnav")
    public String rxnav() {
        return "rxnav";
    }

}
