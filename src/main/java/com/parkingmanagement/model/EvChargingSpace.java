package com.parkingmanagement.model;

public class EvChargingSpace extends Space {

    private double chargingRate;

    public EvChargingSpace(Long id, String spaceNumber, double chargingRate) {
        super(id, spaceNumber);
        this.chargingRate = chargingRate;
    }

    public double getChargingRate() {
        return chargingRate;
    }

    public void setChargingRate(double chargingRate) {
        this.chargingRate = chargingRate;
    }

    @Override
    public String getSpaceType() {
        return "EV_CHARGING";
    }
}