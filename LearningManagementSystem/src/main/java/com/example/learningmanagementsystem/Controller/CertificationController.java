package com.example.learningmanagementsystem.Controller;


import com.example.learningmanagementsystem.Api.ApiResponse;
import com.example.learningmanagementsystem.Model.Certification;
import com.example.learningmanagementsystem.Service.CertificationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/certification")
@RequiredArgsConstructor
public class CertificationController {

    private final CertificationService certificationService;

    // ---------- CRUD ----------

    @GetMapping("/get")
    public ResponseEntity<?> getCertifications() {
        return ResponseEntity.status(200).body(certificationService.getCertifications());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addCertification(@RequestBody @Valid Certification certification, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }
        certificationService.addCertification(certification);
        return ResponseEntity.status(200).body(new ApiResponse("certification added"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateCertification(@PathVariable String id, @RequestBody @Valid Certification certification, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }
        if (certificationService.updateCertification(id, certification)) {
            return ResponseEntity.status(200).body(new ApiResponse("certification updated"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("certification not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCertification(@PathVariable String id) {
        if (certificationService.deleteCertification(id)) {
            return ResponseEntity.status(200).body(new ApiResponse("certification deleted"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("certification not found"));
    }

    // ---------- Logic endpoints ----------

    @GetMapping("/get-by-student/{studentName}")
    public ResponseEntity<?> getByStudent(@PathVariable String studentName) {
        ArrayList<Certification> result = certificationService.getByStudent(studentName);
        if (result.isEmpty()) {
            return ResponseEntity.status(400).body(new ApiResponse("no certifications for this student"));
        }
        return ResponseEntity.status(200).body(result);
    }

    @GetMapping("/get-active")
    public ResponseEntity<?> getActive() {
        ArrayList<Certification> result = certificationService.getActive();
        if (result.isEmpty()) {
            return ResponseEntity.status(400).body(new ApiResponse("no active certifications"));
        }
        return ResponseEntity.status(200).body(result);
    }

    @PutMapping("/revoke/{id}")
    public ResponseEntity<?> revoke(@PathVariable String id) {
        if (certificationService.revoke(id)) {
            return ResponseEntity.status(200).body(new ApiResponse("certification revoked"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("certification not found"));
    }

    @PutMapping("/renew/{id}")
    public ResponseEntity<?> renew(@PathVariable String id) {
        if (certificationService.renew(id)) {
            return ResponseEntity.status(200).body(new ApiResponse("certification renewed for one year"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("certification not found"));
    }
}