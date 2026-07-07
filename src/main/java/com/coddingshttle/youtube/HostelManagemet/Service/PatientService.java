package com.coddingshttle.youtube.HostelManagemet.Service;

import com.coddingshttle.youtube.HostelManagemet.Respository.PatientRepo;
import com.coddingshttle.youtube.HostelManagemet.entity.Patient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Component
public class PatientService {
    @Autowired
    private PatientRepo patientRepo;

    public List<Patient> patientList(){
        List<Patient> list = patientRepo.findAll();
        return list;
    }
}