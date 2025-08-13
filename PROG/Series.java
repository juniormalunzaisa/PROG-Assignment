/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;

/**
 *
 * @author RC_Student_lab
 */
 public class Series {
    private final String id;
    private final String name;
    private final int ageRestriction;
    private final int numberOfEpisodes;

    public Series(String id, String name, int ageRestriction, int numberOfEpisodes) {
        this.id = id;
        this.name = name;
        this.ageRestriction = ageRestriction;
        this.numberOfEpisodes = numberOfEpisodes;
    }

    // Getters only
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAgeRestriction() {
        return ageRestriction;
    }

    public int getNumberOfEpisodes() {
        return numberOfEpisodes;
    }

    @Override
    public String toString() {
        return "SERIES ID: " + id + "\n" +
               "NAME: " + name + "\n" +
               "AGE RESTRICTION: " + ageRestriction + "\n" +
               "EPISODES: " + numberOfEpisodes;
    }

    void setNumberOfEpisodes(int parseInt) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    void setAgeRestriction(int parseInt) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    void setName(String newName) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}

