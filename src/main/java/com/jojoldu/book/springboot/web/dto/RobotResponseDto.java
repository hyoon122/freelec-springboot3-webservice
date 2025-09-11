package com.jojoldu.book.springboot.web.dto;

import com.jojoldu.book.springboot.domain.robots.Robot;
import lombok.Getter;

@Getter
public class RobotResponseDto {

    private Long id;
    private String name;
    private String model;
    private String status;
    private String location;
    private String owner;

    public RobotResponseDto(Robot entity) {
        this.id = entity.getId();
        this.name = entity.getName();
        this.model = entity.getModel();
        this.status = entity.getStatus();
        this.location = entity.getLocation();
        this.owner = entity.getOwner();
    }
}
