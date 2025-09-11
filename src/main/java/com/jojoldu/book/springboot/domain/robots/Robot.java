package com.jojoldu.book.springboot.domain.robots;

import com.jojoldu.book.springboot.domain.BaseTimeEntity;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

// 롬복의 어노테이션
@Getter
@NoArgsConstructor
// JPA의 어노테이션
@Entity
public class Robot {

    private Long id;

    private String name;        // 로봇 이름

    private String model;       // 로봇 모델

    private String status;      // 상태 (ONLINE, OFFLINE, CHARGING, ERROR)

    private String location;    // 위치

    private String owner;       // 소유자 (기존 author 역할)

    @Builder
    public Robot(String name, String model, String status, String location, String owner) {
        this.name = name;
        this.model = model;
        this.status = status;
        this.location = location;
        this.owner = owner;
    }

    public void update(String name, String model, String status, String location, String owner) {
        this.name = name;
        this.model = model;
        this.status = status;
        this.location = location;
        this.owner = owner;
    }
}