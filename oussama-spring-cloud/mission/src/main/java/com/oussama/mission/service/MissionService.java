package com.oussama.mission.service;


import com.oussama.mission.dto.APIResponseDto;
import com.oussama.mission.dto.MissionDto;

public interface MissionService {
    APIResponseDto getMissionById(Long id);
}
