package com.example.Train.service;


import com.example.Train.entity.Schedule;
import com.example.Train.repository.ScheduleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TrainSearchService {

    private ScheduleRepository scheduleRepository;

    public TrainSearchService(ScheduleRepository scheduleRepository){
        this.scheduleRepository=scheduleRepository;
    }

    public List<Schedule> findTrainByStationCode(String sourcecode,String destinationcode){
      return  scheduleRepository.findBySource_StationCodeAndDestination_StationCode(sourcecode,destinationcode);
    }


    public List<Schedule> findTrainByStationName(String sourceName,String destinationName){
        return  scheduleRepository.findBySource_StationNameAndDestination_StationName(sourceName,destinationName);
    }
}
