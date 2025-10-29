package com.oussama.mission.RestControllers;

import com.oussama.mission.dto.APIResponseDto;
import com.oussama.mission.dto.MissionDto;
import com.oussama.mission.service.MissionService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/missions")
@AllArgsConstructor
public class MissionController {

    private MissionService missionService;

    @GetMapping("{id}")
    public ResponseEntity<APIResponseDto> getMissionById(@PathVariable("id") Long id) {
        return new ResponseEntity<APIResponseDto>(
                missionService.getMissionById(id),
                HttpStatus.OK
        );
    }

}
