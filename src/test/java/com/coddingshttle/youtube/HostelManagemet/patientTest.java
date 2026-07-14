package com.coddingshttle.youtube.HostelManagemet;

import com.coddingshttle.youtube.HostelManagemet.Respository.PatientRepo;
import com.coddingshttle.youtube.HostelManagemet.Service.PatientService;
import com.coddingshttle.youtube.HostelManagemet.dto.BldGpCountResponseEntity;
import com.coddingshttle.youtube.HostelManagemet.entity.Patient;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import java.util.List;

@SpringBootTest
public class patientTest {
    @Autowired
    private PatientService patientService;
    @Autowired
    private PatientRepo patientRepo;

    @Test
    public void testPatientRepo(){
        List<Patient> patientList = patientService.patientList();
        System.out.println(patientList);
    }
    @Test
    public void findPatient(){
        Patient patient = patientService.getPatientById((long)2);
        System.out.println(patient);
    }
    @Test
    public void findingByGroupBlood(){
        patientService.findingByGroupBlood();
    }
    @Test
    public void update(){
        int done = patientService.updatenameById("Sarvashva Srivastava", 2L);
        System.out.println(done);
    }
    @Test
    public void countByBloodGroup(){
        List<BldGpCountResponseEntity> grp = patientRepo.CountByBloodGrp();
        System.out.println(grp);
    }
    @Test
    public void allPateint() {
        Page page = patientRepo.findAllPatient(PageRequest.of(0,5));
        int size = page.getTotalPages();
        for(int i = 0; i < size; i++){
            Page<Patient> curr = patientRepo.findAllPatient(PageRequest.of(i,5));
            System.out.println("Page : " + (i + 1));
            curr.getContent().forEach(System.out::println);
            System.out.println();
        }
    }
}
