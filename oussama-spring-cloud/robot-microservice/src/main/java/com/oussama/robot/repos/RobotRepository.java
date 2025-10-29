package com.oussama.robot.repos;

import com.oussama.robot.entities.Robot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RobotRepository extends JpaRepository<Robot, Long> {
    Robot findByModel(String model);
}
