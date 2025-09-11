package com.jojoldu.book.springboot.web.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class RobotUpdateRequestDto {
    private String name;
    private String model;
    private String status;
    private String location;
    private String owner;

    @Builder
    public RobotUpdateRequestDto(String name, String model, String status, String location, String owner) {
        this.name = name;
        this.model = model;
        this.status = status;
        this.location = location;
        this.owner = owner;
    }
}