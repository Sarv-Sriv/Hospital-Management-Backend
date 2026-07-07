package com.coddingshttle.youtube.HostelManagemet.Respository;

import com.coddingshttle.youtube.HostelManagemet.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepo extends JpaRepository<Patient, Long> {
}
