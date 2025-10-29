package com.oussama.robot.RestControllers;

import com.oussama.robot.Dto.RobotDto;
import com.oussama.robot.service.RobotService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/robots")
@RequiredArgsConstructor
public class RobotController {

    private final RobotService robotService;

    @GetMapping("/{model}")
    public ResponseEntity<RobotDto> getRobotByModel(@PathVariable String model) {
        RobotDto robotDto = robotService.getRobotByModel(model);
        return new ResponseEntity<>(robotDto, HttpStatus.OK);
    }
}
