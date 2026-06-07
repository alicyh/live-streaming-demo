package com.example.live.service.impl;

import com.example.live.entity.LiveRoom;
import com.example.live.mapper.LiveRoomMapper;
import com.example.live.service.LiveRoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LiveRoomServiceImpl implements LiveRoomService {

    @Autowired
    private LiveRoomMapper liveRoomMapper;

    @Override
    public LiveRoom create(LiveRoom room) {
        liveRoomMapper.insert(room);
        return room;
    }

    @Override
    public List<LiveRoom> list() {
        return liveRoomMapper.findAll();
    }

    @Override
    public LiveRoom getById(Long id) {
        return liveRoomMapper.findById(id);
    }
}
