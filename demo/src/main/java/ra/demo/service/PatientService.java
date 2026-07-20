package ra.demo.service;

import ra.demo.dto.request.PatientRequest;
import ra.demo.entity.Patient;

public interface PatientService {
    Patient addPatient(PatientRequest patientRequest);
}
