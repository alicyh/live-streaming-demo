package com.example.live.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class LiveRoom {
    private Long id;
    private String title;
    private String streamKey;
    private Long userId;
    private Integer status; // 0: offline, 1: online
    private LocalDateTime createTime;
}
