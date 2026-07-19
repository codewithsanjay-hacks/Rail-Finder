package com.example.Train.controller;

import com.example.Train.entity.Schedule;
import com.example.Train.entity.Station;
import com.example.Train.entity.Train;
import com.example.Train.repository.ScheduleRepository;
import com.example.Train.repository.StationRepository;
import com.example.Train.repository.TrainRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@RestController
@RequestMapping("/test")
public class Test {

    @Autowired
    ScheduleRepository scheduleRepository;

    @Autowired
    StationRepository stationRepository;

    @Autowired
    TrainRepository trainRepository;

    @GetMapping
    public void test(){
        Train  jansadabdiExpress = new Train(null,"jansadabdi express",null);
        Train  KarnatakaExpress = new Train(null,"KarnatakaExpress",null);
        Train RajdaniCentral = new Train(null,"RajdaniCentral",null);
        Train  Hubbliexpress = new Train(null," hubliexpress",null);
        Train vandebharath= new Train(null,"vandebharath",null);

        trainRepository.saveAll(List.of(jansadabdiExpress,Hubbliexpress,KarnatakaExpress,RajdaniCentral,vandebharath));

        Station shivamogga = new Station(null,"Shivamogga","SMG",null,null);
        Station bengaluru = new Station(null,"Bengaluru","SBC",null,null);
        Station mysuru = new Station(null,"Mysuru","MYS",null,null);
        Station hubli = new Station(null,"Hubli","UBL",null,null);
        Station mangalore = new Station(null,"Mangalore","MAQ",null,null);

        stationRepository.saveAll(
                List.of(shivamogga, bengaluru, mysuru, hubli, mangalore)
        );

        Schedule schedule1 = new Schedule(
                null,
                "5:15 AM",
                "09:45 AM",
                jansadabdiExpress,
                shivamogga,
                bengaluru
        );

        Schedule schedule2 = new Schedule(
                null,
                "10:00 AM",
                "12:30 AM",
                KarnatakaExpress,
                bengaluru,
                mysuru
        );

        Schedule schedule3 = new Schedule(
                null,
                "10:00 PM",
                "12:20 AM",
                RajdaniCentral,
                mysuru,
                hubli
        );

        Schedule schedule4 = new Schedule(
                null,
                "02:00 PM",
                "07:10 PM",
                Hubbliexpress,
                hubli,
                mangalore
        );

        Schedule schedule5 = new Schedule(
                null,
                "04:00 PM",
                "09:15 PM",
                vandebharath,
                mangalore,
                shivamogga
        );

        scheduleRepository.saveAll(
                List.of(schedule1, schedule2, schedule3, schedule4, schedule5)
        );

        System.out.println("Data Inserted to database");
    }


}
