package com.jojoldu.book.springboot.web.dto;

import com.jojoldu.book.springboot.domain.robots.Robot;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class RobotSaveRequestDto {
    private String name;
    private String model;
    private String status;
    private String location;
    private String owner;

    @Builder
    public RobotSaveRequestDto(String name, String model, String status, String location, String owner) {
        this.name = name;
        this.model = model;
        this.status = status;
        this.location = location;
        this.owner = owner;
    }

    public Robot toEntity() {
        return Robot.builder()
                .name(name)
                .model(model)
                .status(status)
                .location(location)
                .owner(owner)
                .build();
    }
}