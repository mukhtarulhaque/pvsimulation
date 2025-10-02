package com.codehues.pvsolution.payloads;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class IrradiationDto {
    private Integer id;
    private Integer year;
    private String month;
    private Double glob_hor;
    private Double glob_inc;
    private ProjectDto project;
}
