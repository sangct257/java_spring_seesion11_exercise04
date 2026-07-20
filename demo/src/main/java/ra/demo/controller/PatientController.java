package ra.demo.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.demo.dto.request.PatientRequest;
import ra.demo.dto.response.ApiResponse;
import ra.demo.entity.Patient;
import ra.demo.service.PatientService;

@RestController
@RequestMapping("/api/v1/patients")
public class PatientController {
    @Autowired
    private PatientService patientService;

    @PostMapping
    public ResponseEntity<ApiResponse<Patient>> addPatient(@Valid @RequestBody PatientRequest patientRequest) {
        return new ResponseEntity<>(new ApiResponse<>(
                true,
                "Them moi benh nhan thanh cong",
                patientService.addPatient(patientRequest),
                null,
                HttpStatus.CREATED
        ),HttpStatus.CREATED);
    }
}
