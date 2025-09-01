package com.arkp;

import jakarta.persistence.*;

@Entity
public class Laptop {

    @Id
    private int lid;
    private String lname;
    private int lram;

    @ManyToOne
    private  Student stud;

    public Student getStud() {
        return stud;
    }

    public void setStud(Student stud) {
        this.stud = stud;
    }

    public int getLram() {
        return lram;
    }

    public void setLram(int lram) {
        this.lram = lram;
    }

    public String getLname() {
        return lname;
    }

    public void setLname(String lname) {
        this.lname = lname;
    }

    public int getLid() {
        return lid;
    }

    public void setLid(int lid) {
        this.lid = lid;
    }

    @Override
    public String toString() {
        return "Laptop{" +
                "lid=" + lid +
                ", lname='" + lname + '\'' +
                ", lram=" + lram +
                ", stud=" + stud +
                '}';
    }
}
