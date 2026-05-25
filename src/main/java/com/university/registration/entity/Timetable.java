package com.university.registration.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalTime;

@Entity
@Getter
@Setter
@Table(name = "timetables")
public class Timetable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String dayOfWeek;

    private LocalTime startTime;

    private LocalTime endTime;

    private String roomNumber;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "course_section_id")
    private CourseSection courseSection;
}
