package com.coddingshttle.youtube.HostelManagemet.Service;

import com.coddingshttle.youtube.HostelManagemet.Respository.PatientRepo;
import com.coddingshttle.youtube.HostelManagemet.entity.Patient;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Service
@Component
@NoArgsConstructor
@RequestMapping("/Users")
public class PatientService {
    @Autowired
    private PatientRepo patientRepo;
    @GetMapping
    public List<Patient> patientList(){
        List<Patient> list = patientRepo.findAll();
        return list;
    }
    @GetMapping("/{id}")
    public Patient getPatientById(@PathVariable Long id){
        return patientRepo.findById(id).orElse(null);
    }
    @GetMapping("/{name}")
    public Patient getPatientByName(@PathVariable String name){
        return patientRepo.findByName(name);
    }
    public String findbysomeltter(String name){
        return patientRepo.GETNAME(name);
    }
    public void findingByGroupBlood(){
        List<Object[]> list = patientRepo.countEachBloodGroupType();
        for(Object[] objects: list){
            System.out.println(objects);
        }
    }
    public int updatenameById(String name, Long id){
        int ans = patientRepo.updateUserById(name, id);
        return ans;
    }
}