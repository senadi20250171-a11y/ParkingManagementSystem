
package com.parkingmanagement.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class AccessibleSpace extends Space {

    @JsonCreator
    public AccessibleSpace(
            @JsonProperty("id") Long id,
            @JsonProperty("spaceNumber") String spaceNumber) {

        super(id, spaceNumber);
    }

    @Override
    public String getSpaceType() {
        return "ACCESSIBLE";
    }
}
