package com.oussama.robot;

import com.oussama.robot.entities.Robot;
import com.oussama.robot.repos.RobotRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class RobotMicroserviceApplication {

    public static void main(String[] args) {
        SpringApplication.run(RobotMicroserviceApplication.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner(RobotRepository robotRepository) {
        return args -> {
            robotRepository.save(Robot.builder()
                    .name("RoboOne")
                    .model("RX-100")
                    .batteryLevel(100.0)
                    .status("Active")
                    .build());

            robotRepository.save(Robot.builder()
                    .name("RoboTwo")
                    .model("RX-200")
                    .batteryLevel(90.0)
                    .status("Inactive")
                    .build());
        };
    }

}
