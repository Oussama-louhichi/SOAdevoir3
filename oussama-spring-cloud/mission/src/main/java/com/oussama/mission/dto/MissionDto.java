package com.oussama.mission.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MissionDto {
    private Long id;
    private String title;
    private String description;
    private String model;
    private String name;
}
