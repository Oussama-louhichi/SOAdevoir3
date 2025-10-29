package com.oussama.mission.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RobotDto {
    private Long id;
    private String name;
    private String model;
    private String status;       // e.g., "ACTIVE", "IDLE", "CHARGING"
    private Double batteryLevel; // 0.0 to 100.0
}
