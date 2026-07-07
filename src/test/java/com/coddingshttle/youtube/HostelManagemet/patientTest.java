package com.coddingshttle.youtube.HostelManagemet;

import com.coddingshttle.youtube.HostelManagemet.Service.PatientService;
import com.coddingshttle.youtube.HostelManagemet.entity.Patient;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class patientTest {
    @Autowired
    private PatientService patientService;

    @Test
    public void testPatientRepo(){
        List<Patient> patientList = patientService.patientList();
        System.out.println(patientList);
    }
}
