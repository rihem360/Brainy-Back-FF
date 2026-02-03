package com.Backend.Net4Molly.models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;
@Entity
@IdClass(FriendsListId.class)
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Data
@Builder
public class FriendsList {
    @Id
    @ManyToOne
    @JoinColumn(name = "user",referencedColumnName = "clientId")
    @JsonBackReference
    private User user ;

    @Id
    @ManyToOne
    @JoinColumn(name = "friend",referencedColumnName = "clientId")
    private User friend ;


    private String date ;
}
