package com.example.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "TM_ROLE")
public class TM_ROLE {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    public TM_ROLE() {}

    public TM_ROLE(String name) {
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
