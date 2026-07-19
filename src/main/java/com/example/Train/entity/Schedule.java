package com.example.Train.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@Entity
public class Schedule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;





     private String arrivalTime;

     private String departureTime;

    @ManyToOne
    @JoinColumn(name = "train_id")
    @JsonManagedReference
    private Train train;



     @ManyToOne
     @JoinColumn(name = "source_station_id")
     private Station source;


    @ManyToOne
    @JoinColumn(name = "destination_station_id")
    private Station destination;


    public Schedule(Long id, String arrivalTime, String departureTime, Train train, Station source, Station destination) {
        this.id = id;

        this.arrivalTime = arrivalTime;
        this.departureTime = departureTime;
        this.train = train;
        this.source = source;
        this.destination = destination;
    }
}
