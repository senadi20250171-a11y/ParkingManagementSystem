
package com.parkingmanagement.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class StandardSpace extends Space {

    @JsonCreator
    public StandardSpace(
            @JsonProperty("id") Long id,
            @JsonProperty("spaceNumber") String spaceNumber) {

        super(id, spaceNumber);
    }

    @Override
    public String getSpaceType() {
        return "STANDARD";
    }
}
