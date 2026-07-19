package com.example.Train.entity;


import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.management.ConstructorParameters;
import java.util.List;


@NoArgsConstructor
@Getter
@Setter
@Entity
public class Train {

    @Id
    @GeneratedValue(strategy =GenerationType.IDENTITY)
    private Long id;

    private String trainName;

    @OneToMany(mappedBy = "train",cascade =CascadeType.ALL)
    @JsonBackReference
    private List<Schedule> scheduleList;

    public Train(Long id, String trainName, List<Schedule> scheduleList) {
        this.id = id;
        this.trainName = trainName;
        this.scheduleList = scheduleList;
    }
}