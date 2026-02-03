package com.Backend.Net4Molly.models;

import lombok.*;

import java.io.Serializable;
@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class FriendsListId implements Serializable {

    private User user ;
    private User friend ;
}
