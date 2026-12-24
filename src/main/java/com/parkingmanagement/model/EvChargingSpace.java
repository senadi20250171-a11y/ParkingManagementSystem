
package com.parkingmanagement.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class EvChargingSpace extends Space {

    private double chargingRate;

    @JsonCreator
    public EvChargingSpace(
            @JsonProperty("id") Long id,
            @JsonProperty("spaceNumber") String spaceNumber,
            @JsonProperty("chargingRate") double chargingRate) {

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
