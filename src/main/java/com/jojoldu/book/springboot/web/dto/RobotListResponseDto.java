package com.jojoldu.book.springboot.web.dto;

import com.jojoldu.book.springboot.domain.robots.Robot;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class RobotListResponseDto {
    private Long id;
    private String name;            // title -> name
    private String model;           // author -> model (예시로 넣음, 필요에 따라 조정)
    private String status;          // 추가 가능

    public RobotListResponseDto(Robot entity) {
        this.id = entity.getId();
        this.name = entity.getName();               // entity.getTitle() -> entity.getName()
        this.model = entity.getModel();             // entity.getAuthor() -> entity.getModel()
        this.status = entity.getStatus();           // 상태도 넣고 싶으면 추가
    }
}