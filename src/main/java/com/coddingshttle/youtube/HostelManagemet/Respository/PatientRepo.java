package com.coddingshttle.youtube.HostelManagemet.Respository;

import com.coddingshttle.youtube.HostelManagemet.dto.BldGpCountResponseEntity;
import com.coddingshttle.youtube.HostelManagemet.entity.Patient;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface PatientRepo extends JpaRepository<Patient, Long> {

    Patient findByName(String name);
    @Query("SELECT p FROM Patient p WHERE p.name LIKE CONCAT('%',:name,'%')")
    String  GETNAME(@Param("name") String name);
    @Query("SELECT p.bloodGroup, COUNT(p) FROM Patient p GROUP BY p.bloodGroup")
    List<Object[]> countEachBloodGroupType();
    @Modifying
    @Transactional
    @Query("UPDATE Patient p SET p.name = :name WHERE p.id = :id")
    int updateUserById(@Param("name") String name, @Param("id") Long id);

    @Query("SELECT new com.coddingshttle.youtube.HostelManagemet.dto.BldGpCountResponseEntity(p.bloodGroup, COUNT(p.bloodGroup)) from Patient p GROUP BY p.bloodGroup")
    List<BldGpCountResponseEntity> CountByBloodGrp();

    @Query(value = "SELECT * FROM patient", countQuery = "SELECT COUNT(*) FROM patient",nativeQuery = true)
    Page<Patient> findAllPatient(Pageable pageable);
}
