package com.example.live.mapper;

import com.example.live.entity.LiveRoom;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface LiveRoomMapper {

    @Insert("INSERT INTO live_room (title, stream_key, user_id, status, create_time) " +
            "VALUES (#{title}, #{streamKey}, #{userId}, #{status}, NOW())")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(LiveRoom room);

    @Select("SELECT * FROM live_room")
    List<LiveRoom> findAll();

    @Select("SELECT * FROM live_room WHERE id = #{id}")
    LiveRoom findById(Long id);

    @Update("UPDATE live_room SET title=#{title}, status=#{status} WHERE id=#{id}")
    int update(LiveRoom room);
}
