package com.parkingmanagement.model;

public class AccessibleSpace extends Space {

    public AccessibleSpace(Long id, String spaceNumber) {
        super(id, spaceNumber);
    }

    @Override
    public String getSpaceType() {
        return "ACCESSIBLE";
    }
}