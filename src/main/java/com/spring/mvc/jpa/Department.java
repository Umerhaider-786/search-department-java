package com.spring.mvc.jpa;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

//Author: Umer Haider
//Week 5: Spring Boot JPA
//Date: 05-Oct-25

/**
 * Department entity class mapped to the "department" table in the database.
 * This class represents the Department model with fields corresponding 
 * to table columns: deptNo, deptName, and location.
 */
@Entity
@Table(name = "department") // Maps this class to the "department" table
public class Department {

    @Id
    @Column(name = "deptno")  // Primary key column
    private int depId;

    @Column(name = "deptname")  // Department name column
    private String depName;

    @Column(name = "location")  // Department location column
    private String location;

    /**
     * Default no-argument constructor required by JPA.
     */
    public Department() {                               
    }

    /**
     * Parameterized constructor to initialize Department object.
     * @param depId Department ID
     * @param depName Department name
     * @param location Department location
     */
    public Department(int depId, String depName, String location) {
        super();
        this.depId = depId;
        this.depName = depName;
        this.location = location;
    }

    // ------------------- Getters and Setters -------------------

    public int getDepId() {
        return depId;
    }

    public void setDepId(int id) {
        this.depId = id;
    }

    public String getDepName() {
        return depName;
    }

    public void setdepName(String name) {
        this.depName = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }
}