package com.jojoldu.book.springboot.domain.robots;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface RobotRepository extends JpaRepository<Robot, Long> {

    @Query("SELECT p FROM Posts p ORDER BY p.id DESC")
    List<Robot> findAllDesc();


}