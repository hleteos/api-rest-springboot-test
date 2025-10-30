package com.example.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "TM_USER")
public class TM_USER {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false)
    private String password;

    @ManyToOne
    @JoinColumn(name = "role_id")
    private TM_ROLE role;

    public TM_USER() {}

    public TM_USER(String username, String password, TM_ROLE role) {
        this.username = username;
        this.password = password;
        this.role = role;
    }

    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public TM_ROLE getRole() {
        return role;
    }

    public void setRole(TM_ROLE role) {
        this.role = role;
    }
}
