package com.oussama.mission.service;


import com.oussama.mission.dto.RobotDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

//@FeignClient(url = "http://localhost:8090", value = "ROBOT-MICROSERVICE")
@FeignClient(name = "ROBOT-MICROSERVICE")

public interface APIClient {

    @GetMapping("api/robots/{model}")
    RobotDto getRobotByModel(@PathVariable("model") String model);
}