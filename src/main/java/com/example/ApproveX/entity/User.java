package com.example.ApproveX.entity;

import jakarta.persistence.*;


import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(nullable = false, unique = true)
    private String email;
    private String password;

    @Enumerated(EnumType.STRING)
    private Enums.Role role;

    private int leaveBalance = 20;
    // 🔥 Employee → Manager (Many employees, one manager)
    @ManyToOne
    @JoinColumn(name = "manager_id")
    private User manager;

    // 🔥 Manager → Employees
    @OneToMany(mappedBy = "manager")
    private List<User> team = new ArrayList<>();

    // -------- Constructors --------

    public User() {
    }

    public User(Long id, String name, String email, String password,
                Enums.Role role, int leaveBalance) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
        this.role = role;
        this.leaveBalance = leaveBalance;
    }

    // -------- Getters & Setters --------

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Enums.Role getRole() {
        return role;
    }

    public void setRole(Enums.Role role) {
        this.role = role;
    }

    public int getLeaveBalance() {
        return leaveBalance;
    }

    public void setLeaveBalance(int leaveBalance) {
        this.leaveBalance = leaveBalance;
    }

    public User getManager(){
        return manager;
    }

    public void setManager(User manager){
        this.manager = manager;
    }
}

