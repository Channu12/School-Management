package com.tyss.acoe.schoolManagement.ModelPojo;

import jakarta.persistence.*;
import lombok.*;


@Data
@NoArgsConstructor
@Entity
@Table(name = "Students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long studentId;

    private String firstName;
    private String lastName;
    private int age;
    private String address;
    private long mobileNumber;
}
