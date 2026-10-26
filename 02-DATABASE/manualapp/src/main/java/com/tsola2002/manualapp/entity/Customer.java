package com.tsola2002.manualapp.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;

    private String address;

    private String gender;
}
