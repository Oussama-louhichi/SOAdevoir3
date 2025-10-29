package com.oussama.mission.service;


import com.oussama.mission.dto.APIResponseDto;
import com.oussama.mission.dto.MissionDto;
import com.oussama.mission.dto.RobotDto;
import com.oussama.mission.entities.Mission;
import com.oussama.mission.repos.MissionRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@AllArgsConstructor
@Service
public class MissionServiceImpl implements MissionService {


    // private WebClient webClient;
    private APIClient apiClient ;

    private MissionRepository missionRepository;

    @Override
    public APIResponseDto getMissionById(Long id) {
        Mission mission = missionRepository.findById(id).get();

       /* RobotDto robotDto = webClient.get()
                .uri("http://localhost:8080/api/robots/" + mission.getModel())
                .retrieve()
                .bodyToMono(RobotDto.class)
                .block();*/


        RobotDto robotDto = apiClient.getRobotByModel(mission.getModel());

        MissionDto missionDto = new MissionDto(
                mission.getId(),
                mission.getTitle(),
                mission.getDescription(),
                mission.getModel(),
                robotDto.getName()
        );

        APIResponseDto apiResponseDto = new APIResponseDto();
        apiResponseDto.setMissionDto(missionDto);
        apiResponseDto.setRobotDto(robotDto);

        return apiResponseDto;
    }
}


