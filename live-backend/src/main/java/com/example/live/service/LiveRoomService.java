package com.example.live.service;

import com.example.live.entity.LiveRoom;
import java.util.List;

public interface LiveRoomService {
    LiveRoom create(LiveRoom room);
    List<LiveRoom> list();
    LiveRoom getById(Long id);
}
