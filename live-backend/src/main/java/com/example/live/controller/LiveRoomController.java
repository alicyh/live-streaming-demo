package com.example.live.controller;

import com.example.live.entity.LiveRoom;
import com.example.live.service.LiveRoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/live")
public class LiveRoomController {

    @Autowired
    private LiveRoomService liveRoomService;

    @PostMapping("/create")
    public LiveRoom create(@RequestBody LiveRoom room){
        return liveRoomService.create(room);
    }

    @GetMapping("/list")
    public List<LiveRoom> list(){
        return liveRoomService.list();
    }

    @GetMapping("/{id}")
    public LiveRoom getById(@PathVariable Long id){
        return liveRoomService.getById(id);
    }

}
