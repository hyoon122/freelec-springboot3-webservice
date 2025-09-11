package com.jojoldu.book.springboot.web;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.jojoldu.book.springboot.domain.robots.Robot;
import com.jojoldu.book.springboot.domain.robots.RobotRepository;
import com.jojoldu.book.springboot.web.dto.RobotSaveRequestDto;
import com.jojoldu.book.springboot.web.dto.RobotUpdateRequestDto;

import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class RobotApiControllerTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private RobotRepository robotRepository;

    @AfterEach
    public void tearDown() throws Exception {
        robotRepository.deleteAll();
    }

    @Test
    public void Robot_등록된다() throws Exception {
        // given
        String name = "Robot1";
        String model = "ModelX";
        String status = "ONLINE";
        String location = "Room1";
        String owner = "Owner1";

        RobotSaveRequestDto requestDto = RobotSaveRequestDto.builder()
                .name(name)
                .model(model)
                .status(status)
                .location(location)
                .owner(owner)
                .build();

        String url = "http://localhost:" + port + "/api/v1/robot";

        // when
        ResponseEntity<Long> responseEntity = restTemplate.postForEntity(url, requestDto, Long.class);

        // then
        assertThat(responseEntity.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(responseEntity.getBody()).isGreaterThan(0L);

        List<Robot> all = robotRepository.findAll();
        assertThat(all.get(0).getName()).isEqualTo(name);
        assertThat(all.get(0).getModel()).isEqualTo(model);
        assertThat(all.get(0).getStatus()).isEqualTo(status);
        assertThat(all.get(0).getLocation()).isEqualTo(location);
        assertThat(all.get(0).getOwner()).isEqualTo(owner);
    }

    @Test
    public void Robot_수정된다() throws Exception {
        // given
        Robot savedRobot = robotRepository.save(Robot.builder()
                .name("Robot1")
                .model("ModelX")
                .status("ONLINE")
                .location("Room1")
                .owner("Owner1")
                .build());

        Long updateId = savedRobot.getId();
        String expectedName = "Robot2";
        String expectedModel = "ModelY";
        String expectedStatus = "OFFLINE";
        String expectedLocation = "Room2";
        String expectedOwner = "Owner2";

        RobotUpdateRequestDto requestDto = RobotUpdateRequestDto.builder()
                .name(expectedName)
                .model(expectedModel)
                .status(expectedStatus)
                .location(expectedLocation)
                .owner(expectedOwner)
                .build();

        String url = "http://localhost:" + port + "/api/v1/robot/" + updateId;

        HttpEntity<RobotUpdateRequestDto> requestEntity = new HttpEntity<>(requestDto);

        // when
        ResponseEntity<Long> responseEntity = restTemplate.exchange(url, HttpMethod.PUT, requestEntity, Long.class);

        // then
        assertThat(responseEntity.getStatusCode()).isEqualTo(HttpStatus.OK);

        List<Robot> all = robotRepository.findAll();
        Robot updatedRobot = all.get(0);

        assertThat(updatedRobot.getName()).isEqualTo(expectedName);
        assertThat(updatedRobot.getModel()).isEqualTo(expectedModel);
        assertThat(updatedRobot.getStatus()).isEqualTo(expectedStatus);
        assertThat(updatedRobot.getLocation()).isEqualTo(expectedLocation);
        assertThat(updatedRobot.getOwner()).isEqualTo(expectedOwner);
    }
}