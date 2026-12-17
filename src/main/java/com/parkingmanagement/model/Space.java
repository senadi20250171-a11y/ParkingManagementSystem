package com.parkingmanagement.model;

public abstract class Space {

    private Long id;
    private String spaceNumber;
    private boolean occupied;

    public Space(Long id, String spaceNumber) {
        this.id = id;
        this.spaceNumber = spaceNumber;
        this.occupied = false;
    }

    public Long getId() {
        return id;
    }

    public String getSpaceNumber() {
        return spaceNumber;
    }

    public boolean isOccupied() {
        return occupied;
    }

    public void setOccupied(boolean occupied) {
        this.occupied = occupied;
    }

    public abstract String getSpaceType();
}
