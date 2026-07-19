package com.example.Train.controller;

import com.example.Train.entity.Schedule;
import com.example.Train.service.TrainSearchService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/search")
@CrossOrigin
public class TrainSearchController {

    private TrainSearchService trainSearchService;

    public TrainSearchController(TrainSearchService trainSearchService){
        this.trainSearchService=trainSearchService;
    }


    @GetMapping("/by-code")
    public List<Schedule> searchTrainByCode(@RequestParam String sourcecode,@RequestParam String destinationcode){
        return trainSearchService.findTrainByStationCode(sourcecode.toUpperCase(),destinationcode.toUpperCase());
    }


    @GetMapping("/by-Name")
    public List<Schedule> searchTrainByName(@RequestParam String sourcename,@RequestParam String destinationname){
        return trainSearchService.findTrainByStationName(sourcename.toUpperCase(),destinationname.toUpperCase());
    }



}
