package com.apejungle.tutorial.jpa.hbn;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "tb_person")
public class Person {
    @Id
    @GeneratedValue
    private Long id;

    @Column(name = "uname")
    private String name;
}
