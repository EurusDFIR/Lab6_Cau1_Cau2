package com.example.lab6_bai2;

public class Person {
    private int id;
    private String name;
    private String cmnd;
    private String education;
    private String hobbies;
    private String additionalInfo;

    public Person() {
    }

    public Person(String name, String cmnd, String education, String hobbies, String additionalInfo) {
        this.name = name;
        this.cmnd = cmnd;
        this.education = education;
        this.hobbies = hobbies;
        this.additionalInfo = additionalInfo;
    }

    // Getters and setters
    public int getId() {
        return id;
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

    public String getCmnd() {
        return cmnd;
    }

    public void setCmnd(String cmnd) {
        this.cmnd = cmnd;
    }

    public String getEducation() {
        return education;
    }

    public void setEducation(String education) {
        this.education = education;
    }

    public String getHobbies() {
        return hobbies;
    }

    public void setHobbies(String hobbies) {
        this.hobbies = hobbies;
    }

    public String getAdditionalInfo() {
        return additionalInfo;
    }

    public void setAdditionalInfo(String additionalInfo) {
        this.additionalInfo = additionalInfo;
    }
}