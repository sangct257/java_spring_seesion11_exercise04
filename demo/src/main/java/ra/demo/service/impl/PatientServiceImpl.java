package ra.demo.service.impl;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.demo.dto.request.PatientRequest;
import ra.demo.entity.Patient;
import ra.demo.exception.ResourceNotFoundException;
import ra.demo.repository.PatientRepository;
import ra.demo.service.PatientService;

@Service
@Slf4j
public class PatientServiceImpl implements PatientService {
    @Autowired
    private PatientRepository patientRepository;

    @Override
    public Patient addPatient(PatientRequest patientRequest) {

        log.trace("Bắt đầu thêm bệnh nhân");

        log.info("Tiếp nhận bệnh nhân: {}", patientRequest.getName());

        if (patientRequest.getAge() != null && patientRequest.getAge() > 120) {
            log.warn("Bệnh nhân {} có tuổi bất thường: {}",
                    patientRequest.getName(), patientRequest.getAge());
        }

        Patient patient = Patient.builder()
                .name(patientRequest.getName())
                .email(patientRequest.getEmail())
                .age(patientRequest.getAge())
                .build();

        return patientRepository.save(patient);
    }
}
