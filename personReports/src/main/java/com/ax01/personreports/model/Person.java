/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ax01.personreports.model;

/**
 *
 * @author bill
 */
public class Person {

    private int id;
    private String name;
    private int age;
    private float height;

    public Person(int id, String name, int age, float height) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.height = height;
    }

    
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public float getHeight() {
        return height;
    }
    
    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setHeight(float height) {
        this.height = height;
    }

    @Override
    public String toString() {
        return String.format("%-5d %-20s %-5d %-7.2f",
                this.id,
                this.name,
                this.age,
                this.height);
    }
    
}