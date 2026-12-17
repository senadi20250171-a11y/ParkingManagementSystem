package com.parkingmanagement.model;

public class StandardSpace extends Space {

    public StandardSpace(Long id, String spaceNumber) {
        super(id, spaceNumber);
    }

    @Override
    public String getSpaceType() {
        return "STANDARD";
    }
}