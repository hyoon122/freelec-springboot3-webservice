package com.jojoldu.book.springboot.service;

import com.jojoldu.book.springboot.domain.robots.RobotRepository;
import com.jojoldu.book.springboot.web.dto.RobotListResponseDto;
import com.jojoldu.book.springboot.web.dto.RobotSaveRequestDto;
import com.jojoldu.book.springboot.web.dto.RobotUpdateRequestDto;
import com.jojoldu.book.springboot.web.dto.RobotResponseDto;
import com.jojoldu.book.springboot.domain.robots.Robot;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class RobotService {
    private final RobotRepository robotRepository;

    @Transactional
    public Long save(RobotSaveRequestDto requestDto) {
        return robotRepository.save(requestDto.toEntity()).getId();
    }

    @Transactional
    public Long update(Long id, RobotUpdateRequestDto requestDto) {
        Robot robot = robotRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("해당 게시글이 없습니다. id=" + id));

        // Robot 엔티티에 맞춰 update 메서드 파라미터 수정
        robot.update(
                requestDto.getName(),
                requestDto.getModel(),
                requestDto.getStatus(),
                requestDto.getLocation(),
                requestDto.getOwner()
        );

        return id;
    }
    @Transactional
    public void delete (Long id) {
        Robot robot = robotRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("해당 사용자가 없습니다. id=" + id));

        robotRepository.delete(robot);
    }

    @Transactional(readOnly = true)
    public List<RobotListResponseDto> findAllDesc() {
        return robotRepository.findAllDesc().stream().map(RobotListResponseDto::new).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public RobotResponseDto findById(Long id) {
        Robot entity = robotRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("해당 게시글이 없습니다. id=" + id));

        return new RobotResponseDto(entity);
    }
}