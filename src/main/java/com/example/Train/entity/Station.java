package com.example.Train.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@NoArgsConstructor
@Setter
@Getter
@Entity
public class Station {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String stationName;
    private String stationCode;


    @OneToMany(mappedBy = "source",cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Schedule> sourcescheduleList;

    @OneToMany(mappedBy = "destination",cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Schedule> destinationscheduleList;

    public Station(Long id, String stationName, String stationCode, List<Schedule> sourcescheduleList, List<Schedule> destinationscheduleList) {
        this.id = id;
        this.stationName = stationName;
        this.stationCode = stationCode;
        this.sourcescheduleList = sourcescheduleList;
        this.destinationscheduleList = destinationscheduleList;
    }
}
