package com.example.slackpush.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.connection.stream.ObjectRecord;
import org.springframework.data.redis.connection.stream.StreamRecords;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor

public class StreamPublisherService {

    private final RedisTemplate<String,Object> redisTemplate;

    public void publishEvent(String streamKey,String keyTopic,Object payload){

        ObjectRecord<String,Object> record= StreamRecords.newRecord()
                .ofMap(Map.of(keyTopic,payload))
                .withStreamKey(streamKey);



    }
}
