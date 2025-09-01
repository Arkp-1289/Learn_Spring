package com.arkp;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Demo {

    @Id
    private int id;

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return "Demo{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    private String name;
}
