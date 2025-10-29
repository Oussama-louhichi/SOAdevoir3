package com.oussama.robot.service;

import com.oussama.robot.Dto.RobotDto;
import com.oussama.robot.entities.Robot;
import com.oussama.robot.repos.RobotRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RobotServiceImpl implements RobotService {

    private final RobotRepository robotRepository;

    @Override
    public RobotDto getRobotByModel(String model) {
        Robot robot = robotRepository.findByModel(model);

        if (robot == null) {
            throw new RuntimeException("Robot with model '" + model + "' not found!");
        }

        return new RobotDto(
                robot.getId(),
                robot.getName(),
                robot.getModel(),
                robot.getStatus(),
                robot.getBatteryLevel()
        );
    }
}
