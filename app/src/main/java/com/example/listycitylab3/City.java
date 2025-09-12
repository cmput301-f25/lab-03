package com.example.listycitylab3;

import java.io.Serializable;

// created a new class for cities to provide more features than a string literal
// city class should implement the "Serializable" interface, so that it can be saved into the Bundle
public class City implements Serializable {

    // added two private attributes, name and province
    private String name;
    private String province;

    // added a constructor with two parameters and initialized the class attributes we just declared inside it
    public City(String name, String province) {
        this.name = name;
        this.province = province;
    }

    // added getters for the attributes
    public String getName() {
        return name;
    }
    public String getProvince() {
        return province;
    }

    // added setters to the City class so that I can modify its name and province
    public void setName(String newName){
        this.name = newName;
    }

    public void setProvince(String newProvince){
        this.province = newProvince;
    }

}