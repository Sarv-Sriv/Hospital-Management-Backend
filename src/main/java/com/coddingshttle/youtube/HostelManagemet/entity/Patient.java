package com.coddingshttle.youtube.HostelManagemet.entity;

import com.coddingshttle.youtube.HostelManagemet.entity.BloodType.BloodGroup;
import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@ToString
@Table(
        uniqueConstraints =
    @UniqueConstraint(name = "Unique_person", columnNames = {"name" , "birthDate"})
)
public class Patient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String name;
    @ToString.Exclude
    private LocalDateTime birthDate;
    @Column(nullable = false)
    private String gender;
    private String email;
    @Enumerated(EnumType.STRING)
    private BloodGroup bloodGroup;

    @OneToOne
    @JoinColumn(name = "insaurance_id", unique = true, nullable = true)
    private Insaurance insaurance;

    @OneToMany(mappedBy = "patient")
    private List<Appointment> appointment = new ArrayList<>();
}
