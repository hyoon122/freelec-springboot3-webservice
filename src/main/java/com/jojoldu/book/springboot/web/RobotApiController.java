package com.jojoldu.book.springboot.web;

import com.jojoldu.book.springboot.service.RobotService;
import com.jojoldu.book.springboot.web.dto.RobotSaveRequestDto;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import com.jojoldu.book.springboot.web.dto.RobotResponseDto;
import com.jojoldu.book.springboot.web.dto.RobotUpdateRequestDto;

@RequiredArgsConstructor
@RestController
public class RobotApiController {

    private final RobotService robotService;

    // 로봇 등록
    @PostMapping("/api/v1/robot")
    public Long save(@RequestBody RobotSaveRequestDto requestDto) {
        return robotService.save(requestDto);
    }

    // 로봇 수정
    @PutMapping("/api/v1/robot/{id}")
    public  Long update(@PathVariable Long id, @RequestBody RobotUpdateRequestDto requestDto) {
        return robotService.update(id, requestDto);
    }
    // 로봇 삭제
    @DeleteMapping("/api/v1/robot/{id}")
    public Long delete(@PathVariable Long id) {
        robotService.delete(id);
        return id;
    }

    // 로봇 조회
    @GetMapping("/api/v1/robot/{id}")
    public  RobotResponseDto findById (@PathVariable Long id)
    {
        return robotService.findById(id);
    }
}