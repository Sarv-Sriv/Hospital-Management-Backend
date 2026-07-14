package com.coddingshttle.youtube.HostelManagemet.dto;

import com.coddingshttle.youtube.HostelManagemet.entity.BloodType.BloodGroup;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class BldGpCountResponseEntity {
    private BloodGroup bloodgroup;
    private Long count;
}
