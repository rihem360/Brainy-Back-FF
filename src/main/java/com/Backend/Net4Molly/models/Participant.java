package com.Backend.Net4Molly.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.util.Collection;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
@IdClass(ReactionId.class)
public class Participant {
    @Id
    @ManyToOne
    @JoinColumn(name = "clientId", referencedColumnName = "clientId")
    @OnDelete(action = OnDeleteAction.CASCADE)
    private User user;
    @ManyToOne
    @Id
    @JoinColumn(name = "formation_id", referencedColumnName = "id")
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Post post ;

    private String date ;

}
