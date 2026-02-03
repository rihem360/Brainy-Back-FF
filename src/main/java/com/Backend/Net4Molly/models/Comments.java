package com.Backend.Net4Molly.models;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Comments {
    @Id
    @GeneratedValue
    private long id ;
    private String content ;
    private String date_comment ;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "Post_id", referencedColumnName = "id")
    @JsonBackReference
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JsonIgnore
    private Post post ;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", referencedColumnName = "clientId")
    @OnDelete(action = OnDeleteAction.CASCADE)
    private User user ;
}
