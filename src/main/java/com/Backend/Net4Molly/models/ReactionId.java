package com.Backend.Net4Molly.models;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ReactionId implements Serializable {
    private User user ;
    private Post post ;

}
