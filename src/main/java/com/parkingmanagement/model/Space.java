
package com.parkingmanagement.model;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "type"
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = StandardSpace.class, name = "STANDARD"),
        @JsonSubTypes.Type(value = AccessibleSpace.class, name = "ACCESSIBLE"),
        @JsonSubTypes.Type(value = EvChargingSpace.class, name = "EV_CHARGING")
})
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

    public void setId(Long id) {
        this.id = id;
    }

    public String getSpaceNumber() {
        return spaceNumber;
    }

    public void setSpaceNumber(String spaceNumber) {
        this.spaceNumber = spaceNumber;
    }

    public boolean isOccupied() {
        return occupied;
    }

    public void setOccupied(boolean occupied) {
        this.occupied = occupied;
    }

    public abstract String getSpaceType();
}
