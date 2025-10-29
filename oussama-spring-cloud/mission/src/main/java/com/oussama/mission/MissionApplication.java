package com.oussama.mission;

import com.oussama.mission.entities.Mission;
import com.oussama.mission.repos.MissionRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import org.springframework.web.reactive.function.client.WebClient;


@EnableFeignClients
@SpringBootApplication
public class MissionApplication {

	public static void main(String[] args) {
		SpringApplication.run(MissionApplication.class, args);
	}


    @Bean
    CommandLineRunner commandLineRunner(MissionRepository missionRepository) {
        return args -> {
            missionRepository.save(Mission.builder()
                    .title("Rescue Operation")
                    .description("Perform a critical rescue mission")
                    .model("RX-100")
                    .build());
        };
    }

    @Bean
    public WebClient webClient(){
        return WebClient.builder().build();
    }



}
